import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.*;

public class blobfile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Sk@37370");
			System.out.println("connected");
			
//			PreparedStatement pst=con.prepareStatement("insert into files values(?,?,?,?)");
//			pst.setInt(1, 1);
//			pst.setString(2, "aditi");
//			
//			FileInputStream fis = new FileInputStream("C:\\Users\\Kavita\\OneDrive\\Desktop\\butterfly.jpg");
//			pst.setBlob(3,  fis);
//			
//			FileReader fr = new FileReader("C:\\Users\\Kavita\\OneDrive\\Desktop\\S.txt");
//			pst.setClob(4, fr);
//			
//			pst.executeUpdate();
//			con.close();
			
//			PreparedStatement pst=con.prepareStatement("Select binarydata from files");
//			ResultSet rs=pst.executeQuery();
//			if(rs.next()) {
//			    Blob b = rs.getBlob(1);
//			    byte[] data = b.getBytes(1, (int) b.length());
//
//			    FileOutputStream fos = new FileOutputStream("C:\\Users\\Kavita\\OneDrive\\Documents\\butterfly.jpg");
//			    fos.write(data);
//			    fos.close();
//			}
//			
//			
//			con.commit();
//			con.close();
//			
//			System.out.println("data save");
			
			
			
			PreparedStatement pst=con.prepareStatement("Select text from files where id=1");
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
			    Clob b = rs.getClob(1);
			    Reader r=b.getCharacterStream();
			    
			    
			    FileWriter fw = new FileWriter("C:\\Users\\Kavita\\OneDrive\\Documents\\S.txt");
			 int i;
			 while((i=r.read())!=-1) {
				 fw.write(i);
			 }
			}
			
			
//			con.commit();
			con.close();
			
			System.out.println("data save");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
