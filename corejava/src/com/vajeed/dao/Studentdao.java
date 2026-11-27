package com.vajeed.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;

import com.vajeed.model.Login;
import com.vajeed.model.Studentmodel;
import com.vajeed.utility.Dbconnection;

public class Studentdao implements Studentdaointerface{
	static Connection con  = null;
	String status = "fail";
	public String insertstudent(Studentmodel s) {
		try {
			con = Dbconnection.getconnection();
			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?,?,?)");
			ps.setString(1, s.getFname());
			ps.setString(2, s.getLname());
			ps.setString(3, s.getUsername());
			ps.setString(4, s.getPassword());
			ps.setString(5, s.getPhone());
			int n = ps.executeUpdate();
			if(n>0) {
				status = "success";
			}  
		}
			catch (SQLIntegrityConstraintViolationException e1) {
			    status = "exist";
			}
			
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	public String getstudent(Login ls) {
		try {
			con = Dbconnection.getconnection();
			PreparedStatement ps = con.prepareStatement("select * from student where username  = ? and password = ?");
			
			ps.setString(1, ls.getUsername());
			ps.setString(2, ls.getPassword());
		
			ResultSet  rs = ps.executeQuery();
			int count = 0;
			while(rs.next()) {
				count++;
			}
			if(count>0) {
				status = "success";
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	
	
	}


