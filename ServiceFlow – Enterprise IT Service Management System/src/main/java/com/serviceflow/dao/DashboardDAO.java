
package com.serviceflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.serviceflow.util.DBConnection;

public class DashboardDAO {

	public int getTotalUsers() {
		return getCount("SELECT COUNT(*) FROM users");
	}

	public int getActiveUsers() {
		return getCount("SELECT COUNT(*) FROM users WHERE status = 'ACTIVE'");
	}

	public int getInactiveUsers() {
		return getCount("SELECT COUNT(*) FROM users WHERE status = 'INACTIVE'");
	}

	public int getTotalTickets() {
		return getCount("SELECT COUNT(*) FROM tickets");
	}

	public int getNewTickets() {
		return getCount("SELECT COUNT(*) FROM tickets WHERE status = 'NEW'");
	}

	public int getResolvedTickets() {
		return getCount("SELECT COUNT(*) FROM tickets WHERE status = 'RESOLVED'");
	}

	private int getCount(String sql) {

		int count = 0;

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}
}
