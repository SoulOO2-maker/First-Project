package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.model.User;
import com.service.ServiceChild;
import com.service.ServiceParent;

/**
 * Servlet implementation class DeleteUpdatecontoller
 */
@WebServlet("/DeleteUpdatecontoller")
public class DeleteUpdatecontoller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteUpdatecontoller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		String action=request.getParameter("action");
		ServiceParent obj= new ServiceChild();
		User a=new User();
		if (action.equalsIgnoreCase("delete")) {
			int id=Integer.parseInt(request.getParameter("id"));
			obj.detele(id);
			
			List<User> list = null ;
			
			 try {
				 list = obj.getAll();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 for(User ab:list) {
				 System.out.println(ab.getName()+ab.getAge()+ab.getAddress()+ab.getGender()+ab.getCourse()+ab.getFile_path());
			 }

			request.setAttribute("action", list);
		 RequestDispatcher dispatch = request.getRequestDispatcher("Displaytable.jsp");
		 dispatch.forward(request, response); 
		}
		
		else if(action.equalsIgnoreCase("update")) {
			int id=Integer.parseInt(request.getParameter("id"));
			obj.getUser(id);
			
		a=obj.getUser(id);
			
		request.setAttribute("action", a);
		 RequestDispatcher dispatch = request.getRequestDispatcher("Signup.jsp");
		 dispatch.forward(request, response); 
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
