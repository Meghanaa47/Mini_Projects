package servlets;
import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;

public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String name = request.getParameter("name");
    String regno = request.getParameter("regno");
    String branch = request.getParameter("branch");
    String email = request.getParameter("email");
    String password = request.getParameter("password");
    User user=new User(name,regno,branch,email,password);
    UserDao dao=new UserDao();
   try {
	   if(dao.isregistered(email)) {
		   response.sendRedirect("Register.jsp?error=exist");
		   return;
       }
    if(dao.registerUser(user))
    	response.sendRedirect("Login.jsp");
    else
    	response.sendRedirect("Register.jsp?error=insert_failed");
     }
   catch (Exception e) {
       e.printStackTrace();
       response.sendRedirect("jsp/Register.jsp?error=insert_failed");
   }}}