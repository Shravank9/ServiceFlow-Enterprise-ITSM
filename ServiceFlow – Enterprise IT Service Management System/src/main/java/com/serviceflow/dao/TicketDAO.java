
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.serviceflow.modal.Ticket;
import com.serviceflow.util.DBConnection;

public class TicketDAO {

	// GET ALL TICKETS

	public List<Ticket> getTicketsByUser(int userId, int roleId, int teamId) {

		List<Ticket> tickets = new ArrayList<>();

		String sql = "SELECT t.ticket_id, t.title, " + "creator.full_name AS employee_name, "
				+ "creator.email AS employee_email, " + "c.category_name, t.priority, "
				+ "agent.full_name AS assigned_agent, " + "t.status, t.created_at, " + "t.description, t.updated_at "
				+ "FROM tickets t " + "JOIN users creator ON t.created_by = creator.user_id "
				+ "JOIN categories c ON t.category_id = c.category_id " + "LEFT JOIN ticket_assignments ta "
				+ "ON ta.assignment_id = ( " + "SELECT ta2.assignment_id " + "FROM ticket_assignments ta2 "
				+ "WHERE ta2.ticket_id = t.ticket_id " + "ORDER BY ta2.assigned_at DESC, ta2.assignment_id DESC "
				+ "LIMIT 1 " + ") " + "LEFT JOIN users agent ON ta.assigned_to = agent.user_id ";

		// Employee
		if (roleId == 1) {

			sql += "WHERE t.created_by = ? ";

		}

		// Support Agent
		else if (roleId == 2) {

			sql += "WHERE EXISTS ( " + "SELECT 1 FROM ticket_assignments ta3 " + "WHERE ta3.ticket_id = t.ticket_id "
					+ "AND ta3.assigned_to = ? " + "AND ta3.assignment_status = 'ACTIVE' " + ") ";

		}

		// Team Lead
		else if (roleId == 3) {

			sql += "WHERE ( " + "creator.team_id = ? " + "OR EXISTS ( " + "SELECT 1 FROM ticket_assignments ta3 "
					+ "JOIN users team_agent " + "ON ta3.assigned_to = team_agent.user_id "
					+ "WHERE ta3.ticket_id = t.ticket_id " + "AND ta3.assignment_status = 'ACTIVE' "
					+ "AND team_agent.team_id = ? " + ") " + ") ";

		}

		// Admin
		else if (roleId != 4) {

			return tickets;

		}

		sql += "ORDER BY t.created_at DESC";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			if (roleId == 1 || roleId == 2) {

				ps.setInt(1, userId);

			} else if (roleId == 3) {

				ps.setInt(1, teamId);
				ps.setInt(2, teamId);

			}

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					tickets.add(mapTicket(rs));

				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return tickets;
	}

	// REUSABLE TICKET MAPPING
	private Ticket mapTicket(ResultSet rs) throws Exception {

		Ticket ticket = new Ticket();

		ticket.setTicketId(rs.getInt("ticket_id"));
		ticket.setTitle(rs.getString("title"));
		ticket.setEmployeeName(rs.getString("employee_name"));
		ticket.setCategoryName(rs.getString("category_name"));
		ticket.setPriority(rs.getString("priority"));
		ticket.setAssignedAgent(rs.getString("assigned_agent"));
		ticket.setStatus(rs.getString("status"));
		ticket.setCreatedAt(rs.getString("created_at"));

		return ticket;
	}

	// GET SINGLE TICKET BY ID
	public Ticket getTicketById(int ticketId) {

		Ticket ticket = null;

		String sql = "SELECT " + "t.ticket_id, " + "t.title, " + "t.description, "
				+ "employee.full_name AS employee_name, " + "employee.email AS employee_email, " + "c.category_name, "
				+ "t.priority, " + "t.status, " + "t.created_at, " + "t.updated_at, "
				+ "agent.full_name AS assigned_agent " + "FROM tickets t " + "INNER JOIN users employee "
				+ "ON t.created_by = employee.user_id " + "LEFT JOIN categories c "
				+ "ON t.category_id = c.category_id " + "LEFT JOIN ticket_assignments ta " + "ON ta.assignment_id = ( "
				+ "    SELECT ta2.assignment_id " + "    FROM ticket_assignments ta2 "
				+ "    WHERE ta2.ticket_id = t.ticket_id "
				+ "    ORDER BY ta2.assigned_at DESC, ta2.assignment_id DESC " + "    LIMIT 1 " + ") "
				+ "LEFT JOIN users agent " + "ON ta.assigned_to = agent.user_id " + "WHERE t.ticket_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					ticket = new Ticket();

					ticket.setTicketId(rs.getInt("ticket_id"));
					ticket.setTitle(rs.getString("title"));
					ticket.setDescription(rs.getString("description"));
					ticket.setEmployeeName(rs.getString("employee_name"));
					ticket.setEmployeeEmail(rs.getString("employee_email"));
					ticket.setCategoryName(rs.getString("category_name"));
					ticket.setPriority(rs.getString("priority"));
					ticket.setStatus(rs.getString("status"));
					ticket.setCreatedAt(rs.getString("created_at"));
					ticket.setUpdatedAt(rs.getString("updated_at"));
					ticket.setAssignedAgent(rs.getString("assigned_agent"));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ticket;
	}
}
