
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.serviceflow.util.DBConnection;

public class TicketAccessDAO {

	public boolean canAccessTicket(int ticketId, int userId, int roleId, int teamId) {

		String sql = "";

		// Employee
		if (roleId == 1) {

			sql = "SELECT ticket_id FROM tickets " + "WHERE ticket_id = ? " + "AND created_by = ?";

		}

		// Support Agent
		else if (roleId == 2) {

			sql = "SELECT t.ticket_id " + "FROM tickets t " + "JOIN ticket_assignments ta "
					+ "ON t.ticket_id = ta.ticket_id " + "WHERE t.ticket_id = ? " + "AND ta.assigned_to = ? "
					+ "AND ta.assignment_status = 'ACTIVE'";

		}

		// Team Lead
		else if (roleId == 3) {

			sql = "SELECT t.ticket_id " + "FROM tickets t " + "JOIN users creator "
					+ "ON t.created_by = creator.user_id " + "WHERE t.ticket_id = ? " + "AND ( "
					+ "creator.team_id = ? " + "OR EXISTS ( " + "SELECT 1 FROM ticket_assignments ta "
					+ "JOIN users agent " + "ON ta.assigned_to = agent.user_id " + "WHERE ta.ticket_id = t.ticket_id "
					+ "AND ta.assignment_status = 'ACTIVE' " + "AND agent.team_id = ? " + ") " + ")";

		}

		// Admin
		else if (roleId == 4) {

			sql = "SELECT ticket_id FROM tickets " + "WHERE ticket_id = ?";

		}

		else {

			return false;
		}

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);

			if (roleId == 1 || roleId == 2) {

				ps.setInt(2, userId);

			} else if (roleId == 3) {

				ps.setInt(2, teamId);
				ps.setInt(3, teamId);

			}

			try (ResultSet rs = ps.executeQuery()) {

				return rs.next();
			}

		} catch (Exception e) {

			e.printStackTrace();
			return false;
		}
	}
}
