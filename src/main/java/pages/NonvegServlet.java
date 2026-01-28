package pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import DAO.NonvegDaoImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.Food;

@WebServlet("/nonveg")
public class NonvegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  response.setContentType("text/html");
		    HttpSession ses=request.getSession();
			System.out.println("from nonveg page :"+ses.isNew());
			System.out.println("session id from nonveg page :"+ses.getId());

	        try (PrintWriter pw = response.getWriter()) {
	        
	            pw.println("<html><body>");
	            pw.println("<center>");
	            pw.println("<h2 style=background-color:yellow>NonVeg Menu</h2>");
	          	
	            NonvegDaoImpl dao = new NonvegDaoImpl();
	            List<Food> nonvegList = dao.getFoodByType("nonveg");

	            if (nonvegList.isEmpty()) {
	                pw.println("<p>No nonveg dishes available</p>");
	            } else {
	                pw.println("<form action='Orders' method='post'>");

	                pw.println("<table border='5' cellspacing='0' cellpadding='35'>");
	                pw.println("<tr><th>Dish Name</th><th>Type</th><th>Price</th><th>Orders</th></tr>");

	                for (Food f : nonvegList) {
	                	  pw.println("<tr>");
	                      pw.println("<td><input type='checkbox' name='dish' value='" + f.getDish_name() + "'>"+"</td>");

	                      pw.println("<td>" + f.getDish_name() + "</td>");
	                      pw.println("<td>" + f.getType() + "</td>");
	                      pw.println("<td>" + f.getPrice() + "</td>");

	                     
	                      pw.println("</tr>");
	                  }

	                  pw.println("</table>");
	                  pw.println("<br><input type='submit' value='Order Selected Items'>");

	                  pw.println("<br><a href='menu.html' style='text-decoration:none;background:red; color:white; border-radius:2px;'>Back</a>");
	                  pw.println("<a href='veg' style='text-decoration:none;background:green; color:white; border-radius:2px;'>Veg Menu</a>");
	                  pw.println("<a href='logout' style='text-decoration:none;background:red; color:white; border-radius:2px;'>Logout</a>");

	            }
	            pw.println("</center>");

	            pw.println("</body></html>");
	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	
	}

	

}
