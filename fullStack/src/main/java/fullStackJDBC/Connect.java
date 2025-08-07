package fullStackJDBC;

import java.sql.*;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
//			create();
			read();
	}

	private static void read() throws SQLException {
		String url="jdbc:mysql://localhost:3306/mec";
		String un="root";
		String ps="12345";
		String q="select * from it";
		Connection c=DriverManager.getConnection(url, un, ps);
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery(q);
		System.out.println("rno"+" "+"name"+" "+"Mark");
		while(rs.next()) {
			System.out.println(rs.getInt(1)+"   "+rs.getString(2)+"    "+rs.getInt(3));
		}
		
	}

	private static void create() throws SQLException {
		String url="jdbc:mysql://localhost:3306/mec";
		String un="root";
		String ps="12345";
//		String q="create table IT (rno int ,Name varchar(20),mark int);";
		String q="insert into it values (1,'a',87),(2,'b',89),(3,'c',90)";
		Connection c=DriverManager.getConnection(url, un, ps);
		Statement s=c.createStatement();
		s.executeUpdate(q);
	}

}
