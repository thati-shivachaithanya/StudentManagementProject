package studentManagementProject;
import java.sql.*;
import java.util.Scanner;

public class StudentManagement {

	public static void main(String[] args) throws ClassNotFoundException ,SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","Chaithu@2005");
		Statement st = con.createStatement();
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("\n====Student Mangagement==========");
			System.out.println("1.Add Student");
			System.out.println("2.view All Students");
			System.out.println("3.Update Students");
			System.out.println("4.Delete Students");
			System.out.println("5.Exit");
			int choice=sc.nextInt();
			if(choice==1) {
				System.out.println("Enter Id");
				int id = sc.nextInt();
				System.out.println("Enter name");
				String name=sc.next();
				String query ="insert into project values(?,?)";
				PreparedStatement ps = con.prepareStatement(query);
				ps.setInt(1, id);
				ps.setString(2, name);
				ps.executeUpdate();

				System.out.println("student Added successfully");
			}
			else if(choice==2) {
				ResultSet rs = con.createStatement().executeQuery("select* from project");
				System.out.println("---student list----");
				while(rs.next()) {
					System.out.println(rs.getInt(1) + " - " + rs.getString(2));

				}
			}
			else if(choice==3) {
				System.out.println("Enter id to update");
				int id =sc.nextInt();
				System.out.println("Enter your name");
				String name=sc.next();
				PreparedStatement ps = con.prepareStatement("update project set name=? where id =?");
				ps.setString(1, name);
				ps.setInt(2, id);
				ps.executeUpdate();
				System.out.println("Updated succesfully");

			}
			else if(choice==4) {
				System.out.println("Enter to delete");
				int id =sc.nextInt();
				PreparedStatement ps = con.prepareStatement("Delete from project where id=?");
				ps.setInt(1, id);
				ps.executeUpdate();
				System.out.println("Deleted sucessfully");	

			}
			else if(choice==5){
				System.out.println("Thank u bye");
				break;

			}

		}

	}

}
