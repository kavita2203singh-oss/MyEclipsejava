import java.sql.*;
import java.util.*;
public class menudriven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Sk@37370");
			System.out.println("connected");
			Scanner sc = new Scanner(System.in);
            int choice;
			do {
                System.out.println("MENU");
                System.out.println("1. Insert");
                System.out.println("2. Update");
                System.out.println("3. Delete");
                System.out.println("4. Display");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch(choice) {

                    case 1: 
                        System.out.print("Enter id: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        PreparedStatement ps1 = con.prepareStatement("insert into student1 values(?,?)");
                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.executeUpdate();

                        System.out.println("Data Inserted");
                        ps1.close();
                        break;

                    case 2:
                        System.out.print("Enter id to update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new name: ");
                        String uname = sc.nextLine();

                        PreparedStatement ps2 = con.prepareStatement("update student1 set name=? where id=?");
                        ps2.setString(1, uname);
                        ps2.setInt(2, uid);
                        int rows = ps2.executeUpdate();

                        System.out.println(rows + " row updated");
                        ps2.close();
                        break;

                    case 3:
                        System.out.print("Enter id to delete: ");
                        int did = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement("delete from student1 where id=?");
                        ps3.setInt(1, did);
                        int d = ps3.executeUpdate();

                        System.out.println(d + " row deleted");
                        ps3.close();
                        break;

                    case 4:
                        PreparedStatement ps4 = con.prepareStatement(
                            "select * from student1");
                        ResultSet rs = ps4.executeQuery();

                        while(rs.next()) {
                            System.out.println(
                                rs.getInt(1) + " " + rs.getString(2));
                        }

                        rs.close();
                        ps4.close();
                        break;

                    case 5:
                        System.out.println("Exit");
                        break;

                    default:
                        System.out.println("Invalid choice");

                }

            } while(choice != 5);

            con.close();
            sc.close();
				
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
