
package com.serviceflow.util;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.mindrot.jbcrypt.BCrypt;

public class ResetPasswords {

	public static void main(String[] args) {

		String password = "Test@123";

		String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));

		String sql = "UPDATE users SET password_hash = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, hashedPassword);

			int rows = ps.executeUpdate();

			System.out.println(rows + " user passwords updated.");

			System.out.println("Test password: " + password);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
