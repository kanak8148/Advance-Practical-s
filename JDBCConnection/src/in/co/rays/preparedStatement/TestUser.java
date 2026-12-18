package in.co.rays.preparedStatement;

import java.sql.SQLException;

public class TestUser {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		//add();
		//delete();
		update();

	}

	private static void update() throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		bean.setId(2);
		bean.setName("rahul");
		bean.setAge("21");
		bean.setAddress("indoreess");
		model.update(bean);
		
	}

	private static void delete() throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		bean.setId(1);
		model.delete(bean);

	}

	private static void add() throws ClassNotFoundException, SQLException {

		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		bean.setId(2);
		bean.setName("karshma");
		bean.setAge("21");
		bean.setAddress("indoreess");
		model.add(bean);

	}

}
