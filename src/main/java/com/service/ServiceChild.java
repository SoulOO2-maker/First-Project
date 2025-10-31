package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.connect.DbConnect;
import com.model.User;

public class ServiceChild implements ServiceParent{

		PreparedStatement ps=null;
	
	@Override
	public void save(User user) {
		try {
		String sql="insert into users(name,age,address,gender,course,imagepath)values(?,?,?,?,?,?)";
		
		ps=DbConnect.getConnection().prepareStatement(sql);
		
		ps.setString(1, user.getName());
		ps.setInt(2, user.getAge());
		ps.setString(3, user.getAddress());		
		ps.setString(4, user.getGender());
		ps.setString(5, user.getCourse());
		ps.setString(6, user.getFile_path());
		ps.executeUpdate();
		}
		catch(Exception e){
			System.out.println(e);
		
		}
	}

	@Override
	public List<User> getAll() {
		List<User> list= new ArrayList<User>();
		String sql="select * from users";
		try {
			ps=DbConnect.getConnection().prepareStatement(sql);
			 ResultSet rs = ps.executeQuery();
			 
			 while (rs.next()) {
				 User obj= new User();
				 obj.setId(rs.getInt("id"));
				 obj.setName(rs.getString("name"));
				 obj.setAddress(rs.getString("address"));
				 obj.setGender(rs.getString("gender"));
				 obj.setAge(rs.getInt("age"));
				 obj.setCourse(rs.getString("course"));
				 obj.setFile_path(rs.getString("imagepath"));
				 list.add(obj);
			 }
		} catch (Exception e) {
			
			e.printStackTrace();
		}	
		return list;
	}

	@Override
	public List<User> search (String name) {
		List<User> list= new ArrayList<User>();
		String sql="select * from users where name Ilike ?";
		try {
			ps= DbConnect.getConnection().prepareStatement(sql);
			ps.setString(1, "%"+name+"%");
			ResultSet rs = ps.executeQuery();
			 
			 while (rs.next()) {
				 User obj= new User();
				 obj.setId(rs.getInt("id"));
				 obj.setName(rs.getString("name"));
				 obj.setAddress(rs.getString("address"));
				 obj.setGender(rs.getString("gender"));
				 obj.setAge(rs.getInt("age"));
				 obj.setCourse(rs.getString("course"));
				 obj.setFile_path(rs.getString("imagepath"));
				 list.add(obj);
			 }
			 }
		catch (SQLException e) {
			
			e.printStackTrace();
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
		return list;
	}

	@Override
	public void detele(int id) {
		String sql="delete from users where id=?";
		try {
			ps=DbConnect.getConnection().prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void update(int id, User user) {
		String sql="update users set name=?, age=?, address=?, gender=?, course=?,imagepath=? where id=?";
		try {
			ps=DbConnect.getConnection().prepareStatement(sql);
			
			ps.setString(1, user.getName());
			ps.setInt(2, user.getAge());
			ps.setString(3, user.getAddress());		
			ps.setString(4, user.getGender());
			ps.setString(5, user.getCourse());
			ps.setString(5, user.getFile_path());
			ps.setInt(7, id);
			
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
;		
	}

	@Override
	public User getUser(int id) {

		
		User model=new User();
		try {
		String sql="select * from users where id=?";
		ps=DbConnect.getConnection().prepareStatement(sql);
		ps.setInt(1,id);
		ResultSet rs=ps.executeQuery();
		
	
		while(rs.next()) {
			model.setId(rs.getInt("id"));
			model.setName(rs.getString("name"));
			model.setAddress(rs.getString("address"));
			model.setGender(rs.getString("gender"));
			model.setCourse(rs.getString("course"));
			model.setAge(rs.getInt("age"));
			model.setFile_path(rs.getString("imagepath"));	
		}
		}
		
		catch(Exception ex) {
			System.out.println(ex);
		}
		return model;
	}

 
}
