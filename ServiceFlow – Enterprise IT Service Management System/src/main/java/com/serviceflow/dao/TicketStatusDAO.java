
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.serviceflow.util.DBConnection;

public class TicketStatusDAO {

	// 1. UPDATE TICKET STATUS
	public String updateTicketStatus(int ticketId, int changedBy, String newStatus, String remarks) {

		String status = "failed";

		String selectSQL = "SELECT status FROM tickets WHERE ticket_id = ? FOR UPDATE";

		String updateSQL = "UPDATE tickets SET status = ?, updated_at = CURRENT_TIMESTAMP " + "WHERE ticket_id = ?";

		String historySQL = "INSERT INTO ticket_history " + "(ticket_id, changed_by, old_status, new_status, remarks) "
				+ "VALUES (?, ?, ?, ?, ?)";

		// Validate new status
		if (newStatus == null) {
			return "invalid_status";
		}

		newStatus = newStatus.trim().toUpperCase();

		if (!isValidStatus(newStatus)) {
			return "invalid_status";
		}

		Connection con = null;

		try {

			con = DBConnection.getConnection();

			if (con == null) {
				return "error";
			}

			con.setAutoCommit(false);

			// Step 1: Get previous status
			String oldStatus = null;

			try (PreparedStatement ps = con.prepareStatement(selectSQL)) {

				ps.setInt(1, ticketId);

				try (ResultSet rs = ps.executeQuery()) {

					if (rs.next()) {
						oldStatus = rs.getString("status");
					} else {
						con.rollback();
						return "invalid_ticket";
					}
				}
			}

			// Step 2: Check whether status actually changed
			if (newStatus.equalsIgnoreCase(oldStatus)) {
				con.rollback();
				return "same_status";
			}

			// Step 3: Validate status transition
			if (!isValidTransition(oldStatus, newStatus)) {
				con.rollback();
				return "invalid_transition";
			}

			// Step 4: Update ticket status
			try (PreparedStatement ps = con.prepareStatement(updateSQL)) {

				ps.setString(1, newStatus);
				ps.setInt(2, ticketId);

				int rows = ps.executeUpdate();

				if (rows == 0) {
					throw new SQLException("Ticket status update failed");
				}
			}

			// Step 5: Insert history
			try (PreparedStatement ps = con.prepareStatement(historySQL)) {

				ps.setInt(1, ticketId);
				ps.setInt(2, changedBy);
				ps.setString(3, oldStatus);
				ps.setString(4, newStatus);
				ps.setString(5, remarks);

				int rows = ps.executeUpdate();

				if (rows == 0) {
					throw new SQLException("History insertion failed");
				}
			}

			// Step 6: Commit transaction
			con.commit();

			status = "success";

		} catch (Exception e) {

			e.printStackTrace();

			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException ex) {
					ex.printStackTrace();
				}
			}

			status = "error";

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

		return status;
	}

	// 2. VALIDATE TICKET STATUS
	private boolean isValidStatus(String status) {

		if (status == null) {
			return false;
		}

		return status.equals("IN_PROGRESS") || status.equals("WAITING_FOR_EMPLOYEE") || status.equals("RESOLVED")
				|| status.equals("CLOSED") || status.equals("REOPENED");
	}

	// 3. VALIDATE STATUS TRANSITIONS
	private boolean isValidTransition(String oldStatus, String newStatus) {

		if (oldStatus == null || newStatus == null) {
			return false;
		}

		switch (oldStatus.toUpperCase()) {

		case "ASSIGNED":

			return newStatus.equals("IN_PROGRESS");

		case "IN_PROGRESS":

			return newStatus.equals("WAITING_FOR_EMPLOYEE") || newStatus.equals("RESOLVED");

		case "WAITING_FOR_EMPLOYEE":

			return newStatus.equals("IN_PROGRESS") || newStatus.equals("RESOLVED");

		case "RESOLVED":

			return newStatus.equals("CLOSED") || newStatus.equals("REOPENED");

		case "CLOSED":

			return newStatus.equals("REOPENED");

		case "REOPENED":

			return newStatus.equals("IN_PROGRESS");

		default:

			return false;
		}
	}
}
