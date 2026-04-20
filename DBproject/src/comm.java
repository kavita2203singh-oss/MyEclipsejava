import java.sql.*;


public class comm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Sk@37370");
			System.out.println("connected");
			
			con.setAutoCommit(false);
			Statement st= con.createStatement();
			st.execute("insert into student1 values(14,'ruhi')");
			con.commit();
			
			con.rollback();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
