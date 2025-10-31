package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.model.User;
import com.service.ServiceChild;
import com.service.ServiceParent;

/**
 * Servlet implementation class SearchController
 */
@WebServlet("/SearchController")
public class SearchController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SearchController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
		String uname= request.getParameter("name");
		List<User> list = new ArrayList<User>();
		System.out.println(uname);
		ServiceParent Parent = new ServiceChild();
		if(uname==null|| uname.isEmpty()) {
			list=Parent.getAll();
		}
		else {
		list=Parent.search(uname);
		for(User ab:list) {
//			System.out.println("hx"+ab.getId()+ab.getName()+ab.getAge()+ab.getAddress()+ab.getGender()+ab.getCourse()+ab.getFile_path());
		}
	}
	
		Gson gson= new Gson();
		String json= gson.toJson(list);
		System.out.println(json);
		try (PrintWriter out = response.getWriter()){
			out.print(json);
			out.flush();
	

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
