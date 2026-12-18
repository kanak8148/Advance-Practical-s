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

		pstmt.setInt(1, bean.getId());// 1
		pstmt.setString(2, bean.getName());// kanak
		pstmt.setString(3, bean.getAge());// 21
		pstmt.setString(4, bean.getAddress());// indoressssss

		int i = pstmt.executeUpdate();
		System.out.println("Data Add sucessfullyssss");

	}

	public void delete(UserBean bean) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		PreparedStatement pstmt = conn.prepareStatement("Delete from user where id=?");

		pstmt.setInt(1, bean.getId());

		int i = pstmt.executeUpdate();
		System.out.println("user delete succesfully");
	}

	public void update(UserBean bean) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		PreparedStatement pstmt = conn.prepareStatement("update user set name=? , age=?, address=? where  id=?");

		pstmt.setString(1, bean.getName());
		pstmt.setString(2, bean.getAge());
		pstmt.setString(3, bean.getAddress());
		pstmt.setInt(4, bean.getId());
		int i = pstmt.executeUpdate();
		System.out.println("user update succesafully");

	}
}
