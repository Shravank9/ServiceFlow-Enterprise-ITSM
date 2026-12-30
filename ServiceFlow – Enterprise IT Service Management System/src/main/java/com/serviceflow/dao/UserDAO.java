
package com.serviceflow.dao;

import java.sql.Connection;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import com.serviceflow.modal.User;
import com.serviceflow.util.DBConnection;

public class UserDAO {

	// 1. INSERT USER
	public String addUser(String name, String email, String password, int roleId) {

		String status = "failed";

		String sql = "INSERT INTO users " + "(full_name, email, password_hash, role_id) " + "VALUES (?, ?, ?, ?)";

		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, password);
			ps.setInt(4, roleId);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = "success";
			}

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			status = "error";
		}

		return status;
	}

	// 2. DISPLAY ALL USERS
	public List<User> getAllUsers() {

		List<User> users = new ArrayList<>();

		String sql = "SELECT * FROM users";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			System.out.println("Database connected: " + (con != null));

			while (rs.next()) {

				System.out.println("User found: " + rs.getString("full_name"));

				User user = new User();

				user.setUserId(rs.getInt("user_id"));
				user.setFullName(rs.getString("full_name"));
				user.setEmail(rs.getString("email"));
				user.setRoleId(rs.getInt("role_id"));
				user.setTeamId(rs.getInt("team_id"));
				user.setStatus(rs.getString("status"));

				users.add(user);
			}

			System.out.println("Total users fetched: " + users.size());

		} catch (Exception e) {
			e.printStackTrace();
		}

		return users;
	}

	// 3. UPDATE USER

	public String updateUser(int userId, String name, String email, int roleId) {

		String status = "failed";

		String sql = "UPDATE users SET full_name = ?, email = ?, role_id = ? WHERE user_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, roleId);
			ps.setInt(4, userId);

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

	// 4. DELETE USER
	public String deleteUser(int userId) {

		String status = "failed";

		String sql = "DELETE FROM users WHERE user_id = ?";

		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, userId);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = "success";
			}

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			status = "error";
		}

		return status;
	}

	// 5. GET USER BY ID
	public User getUserById(int userId) {

		User user = null;

		String sql = "SELECT * FROM users WHERE user_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, userId);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					user = new User();

					user.setUserId(rs.getInt("user_id"));
					user.setFullName(rs.getString("full_name"));
					user.setEmail(rs.getString("email"));
					user.setRoleId(rs.getInt("role_id"));
					user.setTeamId(rs.getInt("team_id"));
					user.setStatus(rs.getString("status"));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}

	public String updateUserStatus(int userId, String status) {

		String result = "failed";

		String sql = "UPDATE users SET status = ? WHERE user_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, status);
			ps.setInt(2, userId);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				result = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();
			result = "error";
		}

		return result;
	}

	public List<User> getSupportAgents() {

		List<User> agents = new ArrayList<>();

		String sql = "SELECT user_id, full_name " + "FROM users " + "WHERE role_id = 2 AND status = 'ACTIVE'";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				User user = new User();

				user.setUserId(rs.getInt("user_id"));
				user.setFullName(rs.getString("full_name"));

				agents.add(user);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agents;
	}

	// 8. VALIDATE LOGIN
	public User validateLogin(String email, String password) {

		User user = null;

		String sql = "SELECT * FROM users WHERE email = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, email);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					String hashedPassword = rs.getString("password_hash");

					// Verify entered password against stored BCrypt hash
					if (BCrypt.checkpw(password, hashedPassword)) {

						// Only allow active users
						if ("ACTIVE".equals(rs.getString("status"))) {

							user = new User();

							user.setUserId(rs.getInt("user_id"));
							user.setFullName(rs.getString("full_name"));
							user.setEmail(rs.getString("email"));
							user.setRoleId(rs.getInt("role_id"));
							user.setTeamId(rs.getInt("team_id"));
							user.setStatus(rs.getString("status"));
						}
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}
	// GET SUPPORT AGENTS BY TEAM
	public List<User> getSupportAgents(int teamId) {

	    List<User> agents = new ArrayList<>();

	    String sql = "SELECT user_id, full_name, email, role_id, team_id, status "
	               + "FROM users "
	               + "WHERE role_id = 2 "
	               + "AND status = 'ACTIVE' "
	               + "AND team_id = ? "
	               + "ORDER BY full_name";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, teamId);

	        try (ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {

	                User user = new User();

	                user.setUserId(rs.getInt("user_id"));
	                user.setFullName(rs.getString("full_name"));
	                user.setEmail(rs.getString("email"));
	                user.setRoleId(rs.getInt("role_id"));
	                user.setTeamId(rs.getInt("team_id"));
	                user.setStatus(rs.getString("status"));

	                agents.add(user);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return agents;
	}

}
