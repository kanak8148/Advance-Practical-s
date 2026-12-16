package in.co.rays.preparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserModel {

	public void add(UserBean bean) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		PreparedStatement pstmt = conn.prepareStatement("insert into user values(?,?,?,?)");
		
		pstmt.setInt(1, bean.getId());//1
		pstmt.setString(2, bean.getName());//kanak
		pstmt.setString(3, bean.getAge());//21
		pstmt.setString(4, bean.getAddress());//indoressssss
		
		int i =pstmt.executeUpdate();
		System.out.println("Data Add sucessfullyssss");

	}

}
