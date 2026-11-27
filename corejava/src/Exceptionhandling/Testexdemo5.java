package Exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Testexdemo5 {

	public static void main(String[] args) throws ClassNotFoundException{
		
		try{// TODO Auto-generated method stub
       Class.forName("com.mysql.cj.jdbc.Driver");
       
       Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/vajeed","root","root");
       
//       Statement st = con.createStatement();
       
//       int n = st.executeUpdate("create table if not exists customer ( " +
//                         "cid int auto_increment ," +
//    		             "cname varchar(100), " +
//                         "ccity varchar(100), " + 
//    		             "cphno long , " + 
//                         "primary key(cid))"
//                   );
       
//       int n = st.executeUpdate("insert into customer (cname, ccity, cphno) values" + 
//                                "('vajeed','Hyderbad','8247833026'), " +
//                                "('Rahul', 'Delhi', '9876543211'), " +
//                                "('Ravi', 'Chennai', '9876543212')"
//    		   );
//       
//       if(n>0)
//    	   System.out.println( n + " rows effected");
//       else
//    	   System.out.println("Something went wrong");
//      
       
//       st.close();
       
       PreparedStatement ps = con.prepareStatement(" insert into customer (cname ,ccity,cphno) values (?,?,?)");
       String[][] customers = {
    		   {"Vajeed", "Hyderabad", "8247833026"},
    		    {"Rahul", "Delhi", "9876543211"},
    		    {"Ravi", "Chennai", "9876543212"}
       };
       for(String[] customer:customers) {
    	   ps.setString(1, customer[0]);
    	   ps.setString(2, customer[1]);
    	   ps.setString(3, customer[2]);
    	   
    	   ps.addBatch();
    	   
       }
       
       int[] result = ps.executeBatch();
       System.out.println(result.length + " rows effected");
       con.close();
       
	}catch(Exception e) {
		System.out.println(e);
	}
		}

}
