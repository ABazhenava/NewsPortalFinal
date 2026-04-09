package edu.training.news_portal.dao.constans;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import edu.training.news_portal.dao.pool.ConnectionPool;

public class RoleStatusConstants {

	public static int ROLE_ADMIN_ID;
	public static int ROLE_REPORTER_ID;
	public static int ROLE_USER_ID;
	public static int USER_STATUS_ACTIVE_ID;
	public static int USER_STATUS_BLOCKED_ID;

	static {
		try {
			ConnectionPool pool = ConnectionPool.getInstance();

			try (Connection conn = pool.takeConnection()) {

				ROLE_ADMIN_ID = getId(conn, "roles", "name", "admin");
				ROLE_REPORTER_ID = getId(conn, "roles", "name", "reporter");
				ROLE_USER_ID = getId(conn, "roles", "name", "user");

				USER_STATUS_ACTIVE_ID = getId(conn, "user_statuses", "user_status", "active");
				USER_STATUS_BLOCKED_ID = getId(conn, "user_statuses", "user_status", "blocked");
			}

			System.out.println("=== RoleStatusConstants инициализирован ===");
			System.out.println("ROLE_ADMIN_ID: " + ROLE_ADMIN_ID);
			System.out.println("ROLE_REPORTER_ID: " + ROLE_REPORTER_ID);
			System.out.println("ROLE_USER_ID: " + ROLE_USER_ID);
			System.out.println("USER_STATUS_ACTIVE_ID: " + USER_STATUS_ACTIVE_ID);
			System.out.println("USER_STATUS_BLOCKED_ID: " + USER_STATUS_BLOCKED_ID);

		} catch (Exception e) {
			System.err.println("Ошибка инициализации констант: " + e.getMessage());
			e.printStackTrace();

			ROLE_ADMIN_ID = 1;
			ROLE_REPORTER_ID = 2;
			ROLE_USER_ID = 3;
			USER_STATUS_ACTIVE_ID = 1;
			USER_STATUS_BLOCKED_ID = 2;
		}
	}

	private static int getId(Connection conn, String tableName, String columnName, String value) throws SQLException {
		String sql = "SELECT id FROM " + tableName + " WHERE " + columnName + " = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, value);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("id");
				}
			}
		}
		return -1;
	}

	private RoleStatusConstants() {
	}
}
