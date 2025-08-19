package servlets;
import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.User;

import java.io.IOException;
@WebServlet("/loginservlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws ServletException, IOException {
		String email=rq.getParameter("email");
		String pass=rq.getParameter("pass");
		UserDao dao=new UserDao();
		User user=null;
		try {
			if(!dao.isregistered(email)) {
				rs.sendRedirect("Login.jsp?error=Notregister");
				return;
			}
		     user = dao.loginUser(email,pass);
		}catch(Exception e) {
			e.printStackTrace();
		}
		if(user!=null) {
			HttpSession ss=rq.getSession();
			ss.setAttribute("user", user);
			rs.sendRedirect("profile.jsp");
		}
		else {
			rs.sendRedirect("Login.jsp?error=1");
		}
	}
}
