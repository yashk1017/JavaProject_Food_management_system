package pages;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/menu")
public class Menu extends HttpServlet {
	private static final long serialVersionUID = 1L;

 

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
res.setContentType("text/html");
//PrintWriter pw=res.getWriter();
HttpSession hs=req.getSession();
System.out.println("from menu page :"+hs.isNew());
System.out.println("session id from menu page :"+hs.getId());

		  String type = req.getParameter("type");

		    if("veg".equals(type))
		    {
		        res.sendRedirect("veg");
		    } 
		    else if("nonveg".equals(type))
		    {
		        res.sendRedirect("nonveg");
		    }
		    else {
		        res.sendRedirect("menu.html"); 
		    }

	}

}
