package com.statement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class main {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DbUtil.getConnection();
		System.out.println("connected");
		
		//		Statement st=con.createStatement();
		////		String q ="insert into studentslist values(2,'joe','joe123')";
		////		System.out.println(st.executeUpdate(q));
		////		
//		String q ="""
//				
//			insert into studentslist values(3,'joseph','joseph123'),
//                   (4,'jenny','jenny123'),
//                   (5,'bunty','bunty123')
//                      """;
//		System.out.println(st.executeUpdate(q));
//		
//		
//		
		
		
//		//execute query (String sql);->select
//		ResultSet rs=st.executeQuery("SELECT * FROM STUDENTSLIST");
//		//
//		while(rs.next()) {
//			System.out.println(rs.getString(2));
//			System.out.println(rs.getInt(1));
//			System.out.println(rs.getString(3));
		
		//}
		//PreparedStatements
PreparedStatement ps=con.prepareStatement("insert into studentslist values(?,?,?)");
		
//		ps.setInt(1, 6);
//		ps.setString(2, "kali");
//		ps.setString(3,"kali123");
//		System.out.println(ps);
//		
//		ps.execute();
//		
Scanner sc=new Scanner(System.in);
boolean running=true;  
while(running) {
	System.out.println("Enter id:");
	int a=sc.nextInt();
	ps.setInt(1, a);
	System.out.println("Enter name:");
	String b=sc.nextLine();
	ps.setString(2, b);
	System.out.println("Enter password:");
	String c=sc.nextLine();
	ps.setString(3, c);
	String stop=sc.next();
	if(stop.equals("stop")) {
		running =false;
		System.out.println("stopped");
	} 
}
sc.close();
ps.close();
con.close();

		
		
		
		
		
		
	

	}

}


