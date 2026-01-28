package pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import DAO.NonvegDaoImpl;
import DAO.OrdersDaoImpl;
import DAO.UsersDaoImpl;
import DAO.VegDaoImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.Users;


@WebServlet("/Login")
public class Login_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
				UsersDaoImpl u;
				VegDaoImpl v;
				NonvegDaoImpl n;
				OrdersDaoImpl o;

	public void init(ServletConfig config) throws ServletException {

		try {
			 u=new UsersDaoImpl();
			 v=new VegDaoImpl();
			 n=new NonvegDaoImpl();
			 o=new OrdersDaoImpl();
		}catch (ClassNotFoundException e) {
		
			e.printStackTrace();
		} catch (SQLException e) 
		{
		throw new ServletException("error init()"+getClass().getName(),e);
		
		}
	
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	res.setContentType("text/html");
	PrintWriter pw=res.getWriter();
	
	String username=req.getParameter("uname");
	String password=req.getParameter("pass");
	
	try
	{
		Users user=u.validateUsers(username, password);
		if(user==null) 
		{
			pw.println("<h2> Invalid User </h2>");

			pw.println("<h2><a href='index.html'>Home</a></h2");
		}
		else 
		{
		
			HttpSession ses=req.getSession()	;
			System.out.println("from login page::"+ses.isNew());//if true means new session
			System.out.println("session id is from login ppage is ::"+ses.getId());
			ses.setAttribute("username", user.getUsername());
			
			ses.setAttribute("veg_detail",v);
			ses.setAttribute("orders_detail",o);

			res.sendRedirect("menu");
		}
	}   catch (SQLException e) 
		{
			throw new ServletException("error init()"+getClass().getName(),e);
		}
	
    }
}
	