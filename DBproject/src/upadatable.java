import java.sql.*;

public class upadatable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Sk@37370");
			System.out.println("connected");
			
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			ResultSet rs=st.executeQuery("select id,name from student1");
			
//			rs.absolute(2);
//			rs.updateString("name", "Rahi");
//			rs.updateRow();
//			
//			/*
//			 * rs.beforeFirst(); rs.moveToInsertRow(); rs.updateInt("id",18);
//			 * rs.updateString("name","friend"); rs.insertRow();
//			 */
//			
//			rs.absolute(5);
//			rs.deleteRow();
			
			while(rs.next()) {
				int r=rs.getInt("id");
				if(r==3) {
					rs.updateString("name", "dia");
					rs.updateRow();
				}
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();		
	    }
	}

}
