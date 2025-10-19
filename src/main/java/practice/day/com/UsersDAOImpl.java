package practice.day.com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UsersDAOImpl {

	
	
	//System.out.println(UsersDAOImpl.getAll());
	public static  String getAll() {
		try (Connection connection = DataSource.getConnection()){
			
			String sql = "SELECT * FROM users ";
			
			
		PreparedStatement stmt =	connection.prepareStatement(sql);
		stmt.executeQuery();
		ResultSet rs = stmt.getResultSet();
		
		
		StringBuilder allInfo = new StringBuilder();

		
		while(rs.next()) {
			
			
			String sid =rs.getString(1);
			String susername = rs.getString(2);
			String pass = rs.getString(3);
			
			String Info = (sid +"  " +susername+"  " + pass);
			allInfo.append(Info).append("\n");
			
		}
		
		return allInfo.toString(); 
		
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	
	public void getByID() {
		
			try (Scanner scan = new Scanner(System.in)) {
				System.out.println("Im looking for information");
				System.out.print("Please Enter ID: ");
				int id = scan.nextInt();
				scan.nextLine();
				System.out.println("ID result" + id);
				
try (Connection connect =DataSource.getConnection()){
				String sql = "SELECT username, password FROM users WHERE id = ?";
				PreparedStatement prepareStatement =connect.prepareStatement(sql);
				prepareStatement.setInt(1, id);
				ResultSet rs = prepareStatement.executeQuery();
				while(rs.next()) {
					String username = rs.getString("username");
					String pass = rs.getString("password");
					
					System.out.println(username +"    "+pass);
				}
				
				
				
} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
}
			}
		
	}
	public static void addUser(String uname , String pass) {
		try (Connection connection = DataSource.getConnection()){
			String sql = "INSERT INTO users (username, password)"+
						" VALUES (?, ?)";
			PreparedStatement stmt = connection.prepareCall(sql);
			
			stmt.setString(1,uname);
			stmt.setString(2, pass);
			System.out.println("Successfully created");
			System.out.print(uname + pass);
			stmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("username or password already used!");
			e.printStackTrace();
			
		}
			
	}
	
	public static void updateUser(String user, String pass, int id) {
		try (Connection connection = DataSource.getConnection()){
			String sql = "UPDATE users SET username = ? , password = ? WHERE id = ?";
			PreparedStatement stmt = connection.prepareStatement(sql);
			
			stmt.setString(1, user);
			stmt.setString(2, pass);
			stmt.setInt(3, id);
			stmt.executeUpdate();
			System.out.print("Success Update!");
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void deleteUser(int id) {
		try (Connection connection = DataSource.getConnection()){
			String sql = "DELETE FROM  users WHERE id = ?";
			PreparedStatement stmt = connection.prepareCall(sql);
			
			stmt.setInt(1, id);
	
			System.out.print("Sussfully delete!");
			
			stmt.executeUpdate();
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
}
