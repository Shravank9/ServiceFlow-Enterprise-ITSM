
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.serviceflow.util.DBConnection;

public class TicketAssignmentDAO {

    // 1. ASSIGN / REASSIGN TICKET
    public String assignTicket(
            int ticketId,
            int agentId,
            int assignedBy,
            int roleId,
            int teamId) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                return "error";
            }

            con.setAutoCommit(false);

            // Step 1: Verify logged-in user from database
            String actorSQL =
                    "SELECT role_id, team_id, status "
                  + "FROM users WHERE user_id = ? FOR UPDATE";

            int actualRoleId;
            int actualTeamId;

            try (PreparedStatement ps = con.prepareStatement(actorSQL)) {

                ps.setInt(1, assignedBy);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()
                            || !"ACTIVE".equals(rs.getString("status"))) {

                        con.rollback();
                        return "unauthorized";
                    }

                    actualRoleId = rs.getInt("role_id");
                    actualTeamId = rs.getInt("team_id");

                    if (rs.wasNull()) {
                        actualTeamId = 0;
                    }
                }
            }

            // Step 2: Verify role and team match the session
            if (actualRoleId != roleId
                    || actualTeamId != teamId) {

                con.rollback();
                return "unauthorized";
            }

            // Only Admin and Team Lead can assign tickets
            if (actualRoleId != 3 && actualRoleId != 4) {

                con.rollback();
                return "unauthorized";
            }

            // Step 3: Validate ticket and get creator's team
            String ticketSQL =
                    "SELECT t.status, creator.team_id "
                  + "FROM tickets t "
                  + "INNER JOIN users creator "
                  + "ON t.created_by = creator.user_id "
                  + "WHERE t.ticket_id = ? FOR UPDATE";

            String oldStatus;
            int creatorTeamId;

            try (PreparedStatement ps = con.prepareStatement(ticketSQL)) {

                ps.setInt(1, ticketId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {

                        con.rollback();
                        return "invalid_ticket";
                    }

                    oldStatus = rs.getString("status");

                    creatorTeamId = rs.getInt("team_id");

                    if (rs.wasNull()) {
                        creatorTeamId = 0;
                    }
                }
            }

            // Step 4: Team Lead ticket authorization
            if (actualRoleId == 3) {

                boolean ticketBelongsToTeam =
                        creatorTeamId == actualTeamId;

                if (!ticketBelongsToTeam) {

                    String assignedTeamSQL =
                            "SELECT u.team_id "
                          + "FROM ticket_assignments ta "
                          + "INNER JOIN users u "
                          + "ON ta.assigned_to = u.user_id "
                          + "WHERE ta.ticket_id = ? "
                          + "AND ta.assignment_status = 'ACTIVE' "
                          + "ORDER BY ta.assigned_at DESC, "
                          + "ta.assignment_id DESC LIMIT 1";

                    try (PreparedStatement ps =
                            con.prepareStatement(assignedTeamSQL)) {

                        ps.setInt(1, ticketId);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (rs.next()) {

                                int assignedTeamId =
                                        rs.getInt("team_id");

                                ticketBelongsToTeam =
                                        !rs.wasNull()
                                        && assignedTeamId == actualTeamId;
                            }
                        }
                    }
                }

                if (!ticketBelongsToTeam) {

                    con.rollback();
                    return "unauthorized";
                }
            }

            // Step 5: Validate Support Agent
            String agentSQL =
                    "SELECT user_id FROM users "
                  + "WHERE user_id = ? "
                  + "AND role_id = 2 "
                  + "AND status = 'ACTIVE' "
                  + (actualRoleId == 3 ? "AND team_id = ?" : "");

            try (PreparedStatement ps = con.prepareStatement(agentSQL)) {

                ps.setInt(1, agentId);

                if (actualRoleId == 3) {
                    ps.setInt(2, actualTeamId);
                }

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {

                        con.rollback();
                        return "invalid_agent";
                    }
                }
            }

            // Step 6: Deactivate previous assignment
            String deactivateSQL =
                    "UPDATE ticket_assignments "
                  + "SET assignment_status = 'INACTIVE' "
                  + "WHERE ticket_id = ? "
                  + "AND assignment_status = 'ACTIVE'";

            try (PreparedStatement ps =
                    con.prepareStatement(deactivateSQL)) {

                ps.setInt(1, ticketId);
                ps.executeUpdate();
            }

            // Step 7: Insert new assignment
            String insertSQL =
                    "INSERT INTO ticket_assignments "
                  + "(ticket_id, assigned_to, assigned_by, "
                  + "assignment_status) "
                  + "VALUES (?, ?, ?, 'ACTIVE')";

            try (PreparedStatement ps =
                    con.prepareStatement(insertSQL)) {

                ps.setInt(1, ticketId);
                ps.setInt(2, agentId);
                ps.setInt(3, assignedBy);

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Assignment insertion failed");
                }
            }

            // Step 8: Update ticket status
            String updateSQL =
                    "UPDATE tickets "
                  + "SET status = 'ASSIGNED' "
                  + "WHERE ticket_id = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(updateSQL)) {

                ps.setInt(1, ticketId);

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Ticket update failed");
                }
            }

            // Step 9: Insert ticket history
            String historySQL =
                    "INSERT INTO ticket_history "
                  + "(ticket_id, changed_by, old_status, "
                  + "new_status, remarks) "
                  + "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps =
                    con.prepareStatement(historySQL)) {

                ps.setInt(1, ticketId);
                ps.setInt(2, assignedBy);
                ps.setString(3, oldStatus);
                ps.setString(4, "ASSIGNED");

                ps.setString(
                    5,
                    "Ticket assigned to Support Agent ID: " + agentId
                );

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("History insertion failed");
                }
            }

            // Step 10: Commit transaction
            con.commit();

            return "success";

        } catch (Exception e) {

            e.printStackTrace();

            if (con != null) {

                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            return "error";

        } finally {

            if (con != null) {

                try {
                    con.setAutoCommit(true);
                    con.close();

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    // 2. VALIDATE SUPPORT AGENT
    public boolean isValidSupportAgent(int agentId) {

        String sql =
                "SELECT user_id FROM users "
              + "WHERE user_id = ? "
              + "AND role_id = 2 "
              + "AND status = 'ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, agentId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // 3. VALIDATE TICKET
    public boolean isValidTicket(int ticketId) {

        String sql =
                "SELECT ticket_id FROM tickets "
              + "WHERE ticket_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
