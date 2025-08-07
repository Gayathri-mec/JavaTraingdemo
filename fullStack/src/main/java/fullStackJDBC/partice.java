package fullStackJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class partice {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
//		create();
//		insert();
//		read();
		grade();

	}
	private static void grade() throws SQLException {
		String url="jdbc:mysql://localhost:3306/mec";
		String un="root";
		String ps="12345";
		Connection c=DriverManager.getConnection(url, un, ps);
		String q="select * from CSE order by mark desc limit 3;";
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery(q);
		
		while(rs.next()) {
			int mark=rs.getInt(3);
			if(mark>=90) {
				System.out.println(rs.getString(2)+" "+"A Grade");
			}
			else if(mark>=80 && mark<90) {
				System.out.println(rs.getString(2)+" "+"B Grade");
			}
			else if(mark>=70 && mark<80) {
				System.out.println(rs.getString(2)+" "+"C Grade");
			}
			else {
				System.out.println(rs.getString(1)+" "+"U grade");
			}
		}
		
	}
	private static void read() throws SQLException {
		String url="jdbc:mysql://localhost:3306/mec";
		String un="root";
		String ps="12345";
		String q="select * from CSE";
		Connection c=DriverManager.getConnection(url, un, ps);
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery(q);

		while(rs.next()) {
			System.out.println(rs.getInt(1)+"   "+rs.getString(2)+"    "+rs.getInt(3));
		}
		
	}

	private static void create() throws SQLException {
		String url="jdbc:mysql://localhost:3306/mec";
		String un="root";
		String ps="12345";
		String q="create table CSE (rno int ,Name varchar(20),mark int);";
		Connection c=DriverManager.getConnection(url, un, ps);
		Statement s=c.createStatement();
		s.executeUpdate(q);
	}
	static void insert() throws SQLException {
	    Scanner sc = new Scanner(System.in);
	    String url = "jdbc:mysql://localhost:3306/mec";
	    String un = "root";
	    String ps = "12345";
	    int n=sc.nextInt();
	    
	    while(n-- >0) {
	    	
	    
	    System.out.print("Enter Roll No: ");
	    int rno = sc.nextInt();
	    sc.nextLine();
	    System.out.print("Enter Name: ");
	    String name = sc.next();
	    System.out.print("Enter Mark: ");
	    int mark = sc.nextInt();
	    
	    Connection c = DriverManager.getConnection(url, un, ps);
	    
//	    String q = "INSERT INTO CSE  VALUES("+rno+",'"+name+"',"+mark+");";
//	    Statement s=c.createStatement();
//	    s.executeUpdate(q);
	    
	    
	    String q = "INSERT INTO CSE (rno,name,mark) VALUES(?,?,?);";
	    PreparedStatement psmt = c.prepareStatement(q);
	    psmt.setInt(1, rno);
	    psmt.setString(2, name);
	    psmt.setInt(3, mark);
	    psmt.executeUpdate();
	    
	    c.close();}
	    sc.close();
	}

}
