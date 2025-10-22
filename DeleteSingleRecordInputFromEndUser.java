package Delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteSingleRecordInputFromEndUser {
	static final String Driver_name = "com.sql.cj.jdbs.driver";
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "admin";

	public static void main(String[] args) {
		try (Connection con = DriverManager.getConnection(jdbc_url, username, password);
				Scanner sc = new Scanner(System.in);) {
			System.out.println("enter id to delete : ");
			int id = sc.nextInt();
			String sql = "DELETE FROM EMPLOYEE WHERE EID=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			System.out.println(rows + "record delect successfully");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
