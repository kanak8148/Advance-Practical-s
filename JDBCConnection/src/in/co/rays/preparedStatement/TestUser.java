package in.co.rays.preparedStatement;

import java.sql.SQLException;

public class TestUser {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		
		bean.setId(1);
		bean.setName("kanak");
		bean.setAge("21");
		bean.setAddress("indoreess");
		model.add(bean);
		
		
		
	}

}
