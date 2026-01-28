package pages;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet(urlPatterns="/logout")
public class Logout<User> extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		try(PrintWriter pw=response.getWriter()){
			HttpSession ses=request.getSession();
			System.out.println("from logout page"+ses.isNew());
			System.out.println("session id from logot page "+ses.getId());
			
			 String username = (String) ses.getAttribute("username");
			if(username !=null) {
				pw.println("<h1  style='text-align:center' > Hello ,"+username+"</h1>");
				ses.invalidate();
				pw.println("<h1  style='text-align:center'> You have logged out</h1>");
			
				pw.print("<h2  style='text-align:center'><a href='index.html'>home</a></h2>");
			}
			else {
				pw.println("<h1 style='text-align:center'> No orders...</h1>");
				
				pw.println("<h1 style='text-align:center'> You have logged out</h1>");
				pw.print("<h1 style='text-align:center ; text-decoration:none;color:red'><a href='index.html'>home</a></h1>");
				ses.invalidate();
			}
		}
		
	
		
	}

}
