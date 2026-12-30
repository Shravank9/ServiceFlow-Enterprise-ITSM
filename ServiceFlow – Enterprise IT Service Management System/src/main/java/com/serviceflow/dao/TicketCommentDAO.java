
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.serviceflow.modal.TicketComment;
import com.serviceflow.util.DBConnection;

public class TicketCommentDAO {

	// 1. ADD COMMENT
	public String addComment(int ticketId, int userId, String comment) {

		String status = "failed";

		String sql = "INSERT INTO ticket_comments " + "(ticket_id, user_id, comment) " + "VALUES (?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);
			ps.setInt(2, userId);
			ps.setString(3, comment);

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

	// 2. GET COMMENTS BY TICKET ID

	public List<TicketComment> getCommentsByTicketId(int ticketId) {

		List<TicketComment> comments = new ArrayList<>();

		String sql = "SELECT tc.comment_id, tc.ticket_id, tc.user_id, " + "tc.comment, tc.created_at, u.full_name "
				+ "FROM ticket_comments tc " + "INNER JOIN users u ON tc.user_id = u.user_id "
				+ "WHERE tc.ticket_id = ? " + "ORDER BY tc.created_at ASC, tc.comment_id ASC";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					TicketComment comment = new TicketComment();

					comment.setCommentId(rs.getInt("comment_id"));
					comment.setTicketId(rs.getInt("ticket_id"));
					comment.setUserId(rs.getInt("user_id"));
					comment.setComment(rs.getString("comment"));
					comment.setCreatedAt(rs.getString("created_at"));
					comment.setUserName(rs.getString("full_name"));

					comments.add(comment);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return comments;
	}

}
