package com.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.model.User;
import com.service.ServiceChild;
import com.service.ServiceParent;

/**
 * Servlet implementation class Signup
 */
@WebServlet("/Signup")
@MultipartConfig
public class Signup extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Signup() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		hello
		doGet(request, response);
		String name=request.getParameter("name");
		String ageStr=request.getParameter("age");
		int age = 0;
		if (ageStr != null && !ageStr.trim().isEmpty()) {
			try {
			
		    age = Integer.parseInt(ageStr);
		}
			catch(NumberFormatException e){
				System.out.println(e);
				age=0;
			}} 
		String address=request.getParameter("address");
		String gender=request.getParameter("gender");
		String course=request.getParameter("course");
		Part imgpart = request.getPart("img");
		String id= request.getParameter("id");
		
		
		String filename = Paths.get(imgpart.getSubmittedFileName()).getFileName().toString();
		String filepath = getServletContext().getRealPath("")+File.separator+"Images";
		
		File imgfile = new File(filepath);
		if(!imgfile.exists()) {
			imgfile.mkdirs();
		}
		
		String ufilename = null ;
		
		if(filename!=null && !filename.trim().isEmpty()) {
			ufilename = System.currentTimeMillis()+"_"+filename;
			String imgpath = filepath+File.separator+ufilename;
			
           try(InputStream stream = imgpart.getInputStream()) {
        	   Files.copy(stream, Paths.get(imgpath));
           }catch(Exception e){
        	   System.out.println(e);
           }
		}
		
		User obj= new User();
		
		obj.setName(name);
		obj.setAge(age);
		obj.setAddress(address);
		obj.setGender(gender);
		obj.setCourse(course);
		obj.setFile_path(ufilename);
		 
		ServiceParent obj1= new ServiceChild();
	if(id==null||id.trim().isEmpty()) {
		obj1.save(obj);
	}
	else {
		obj1.update(Integer.parseInt(id), obj);
	}
		List<User> list = null ;
		
		 try {
			 list = obj1.getAll();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		request.setAttribute("action", list);
	 RequestDispatcher dispatch = request.getRequestDispatcher("Displaytable.jsp");
	 dispatch.forward(request, response);
	}

}
