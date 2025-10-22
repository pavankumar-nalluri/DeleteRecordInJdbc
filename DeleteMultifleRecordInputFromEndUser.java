package Delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteMultifleRecordInputFromEndUser {
	static final String Driver_name = "com.sql.cj.jdbs.driver";
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "admin";
	public static void main(String[] args) {
		try (Connection con = DriverManager.getConnection(jdbc_url, username, password);
				Scanner sc = new Scanner(System.in);

		) {
			System.out.println("enter Ids to delete(common separated);");
			String input = sc.next();
			String[] ids = input.split(",");
			String sql = "DELETE FROM EMPLOYEE WHERE EID=?";
			PreparedStatement ps = con.prepareStatement(sql);
			for (String EidStr : ids) {
				ps.setInt(1, Integer.parseInt(EidStr.trim()));
				ps.addBatch();
			}
			int[] rows = ps.executeBatch();
			System.out.println(rows.length + "records delete successfully");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}