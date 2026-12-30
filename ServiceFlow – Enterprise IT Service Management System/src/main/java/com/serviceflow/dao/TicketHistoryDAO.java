
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.serviceflow.modal.TicketHistory;
import com.serviceflow.util.DBConnection;

public class TicketHistoryDAO {

	// 1. ADD TICKET HISTORY
	public String addHistory(int ticketId, int changedBy, String oldStatus, String newStatus, String remarks) {

		String status = "failed";

		String sql = "INSERT INTO ticket_history " + "(ticket_id, changed_by, old_status, new_status, remarks) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);
			ps.setInt(2, changedBy);
			ps.setString(3, oldStatus);
			ps.setString(4, newStatus);
			ps.setString(5, remarks);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();
			status = "error";
		}

		return status;
	}

	// 2. GET HISTORY BY TICKET ID
	public List<TicketHistory> getHistoryByTicketId(int ticketId) {

		List<TicketHistory> historyList = new ArrayList<>();

		String sql = "SELECT th.history_id, th.ticket_id, th.changed_by, "
				+ "th.old_status, th.new_status, th.remarks, th.changed_at, " + "u.full_name "
				+ "FROM ticket_history th " + "INNER JOIN users u ON th.changed_by = u.user_id "
				+ "WHERE th.ticket_id = ? " + "ORDER BY th.changed_at ASC, th.history_id ASC";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					TicketHistory history = new TicketHistory();

					history.setHistoryId(rs.getInt("history_id"));
					history.setTicketId(rs.getInt("ticket_id"));
					history.setChangedBy(rs.getInt("changed_by"));

					history.setOldStatus(rs.getString("old_status"));
					history.setNewStatus(rs.getString("new_status"));
					history.setRemarks(rs.getString("remarks"));
					history.setChangedAt(rs.getString("changed_at"));

					history.setChangedByName(rs.getString("full_name"));

					historyList.add(history);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return historyList;
	}
}
