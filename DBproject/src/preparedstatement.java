import java.util.*;
import java.sql.*;
public class preparedstatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Sk@37370");
			System.out.println("connected");
			
			//String query="insert into student1 values(?,?)";
			//PreparedStatement pst =con.prepareStatement(query);
			//pst.setInt(1, 10);
			//pst.setString(2,  "ram");
			//pst.executeUpdate();
			
			//pst.setInt(1, 11);
			//pst.setString(2,  "alia");
			//pst.executeUpdate();
			Scanner s = new Scanner(System.in);
			 System.out.print("Enter ID: ");
	            int id = s.nextInt();
	            System.out.print("Enter Name: ");
	            String name = s.next();
	            String query = "insert into student1 values(?, ?)";
	            PreparedStatement pstt = con.prepareStatement(query);
	            pstt.setInt(1, id);      
	            pstt.setString(2, name); 
	            pstt.executeUpdate();

			String query1="update student1 set name=? where id=?";
			PreparedStatement pst =con.prepareStatement(query1);
			pst.setString(1, "sita");
			pst.setInt(2, 2);
			pst.executeUpdate();
			
			String query2 = "delete from student1 where id=?";
			PreparedStatement pst1 = con.prepareStatement(query2);
			pst1.setInt(1, 4);
			pst1.executeUpdate();
			
			String query3="Select * from student1";
			PreparedStatement pst2 =con.prepareStatement(query3);
			ResultSet rs=pst2.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString("name"));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
