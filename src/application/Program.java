package application;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import db.DB;

public class Program {

	public static void main(String[] args) {
		
		
		Connection conn = null;
		Statement st = null; 
		ResultSet rs = null; 
		
		try { 
			conn = DB.getConnection();
			st = conn.createStatement();
			rs = st.executeQuery("select * from seller");

			while (rs.next()) { 
				System.out.println("Seller Id: " + rs.getInt("Id") + ", name: " + rs.getString("Name") + ", department ID: " + rs.getInt("DepartmentId"));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			DB.closeResultSet(rs);
			DB.closeStatement(st);
			DB.closeConnection();
		}
	}

}
