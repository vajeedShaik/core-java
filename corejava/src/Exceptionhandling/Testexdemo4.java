package Exceptionhandling;
import java.sql.*;
public class Testexdemo4  {

	public static void main(String[] args) throws ClassNotFoundException{
		
 try {
   //Loading or registering the class name 
	Class.forName("com.mysql.cj.jdbc.Driver");
	//conncetion establishment
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/vajeed","root","root");
	//statement creation 
	Statement st = con.createStatement();
	//exceute the query 
	int n = st.executeUpdate("update student set sname='shaik vajeed' where sid=1");
	if(n>0) {
		System.out.println(n + " rows effected");
	}else {
		System.out.println("something went wrong here  !!");
	}
	//close the conncetion 
	con.close();
	
 }catch(Exception e) {
	 System.out.println(e);
 }
	
}
	
}
