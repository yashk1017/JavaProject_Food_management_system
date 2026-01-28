package pages;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import DAO.VegDaoImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.Food;

@WebServlet("/veg")
public class Vegservlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");


        try (PrintWriter pw = response.getWriter()) {

            pw.println("<html><body>");
            pw.println("<center>");
           

            pw.println("<h2 style=background-color:yellow>Veg Menu</h2>");

            VegDaoImpl dao = new VegDaoImpl();
            List<Food> vegList = dao.getFoodByType("veg");

            if (vegList.isEmpty()) {
                pw.println("<p>No veg dishes available</p>");
            } else {

      
                pw.println("<form action='Orders' method='post'>");

                pw.println("<table border='5' cellspacing='0' cellpadding='35'>");
                pw.println("<tr><th>Select</th><th>Dish Name</th><th>Type</th><th>Price</th></tr>");

                for (Food f : vegList) {
                    pw.println("<tr>");

                    pw.println("<td>");
                    pw.println("<input type='checkbox' name='dish' value='" + f.getDish_name() + "'>");
                    pw.println("</td>");

                    pw.println("<td>" + f.getDish_name() + "</td>");
                    pw.println("<td>" + f.getType() + "</td>");
                    pw.println("<td>" + f.getPrice() + "</td>");

                    pw.println("</tr>");
                }

                pw.println("</table>");

                pw.println("<br>");
                pw.println("<input type='submit' value='Order Selected Items'>");
                pw.println("</form>");
            }

            pw.println("<br><a href='menu.html' style='text-decoration:none;background:red; color:white; border-radius:2px;'>Back</a>");
            pw.println("<a href='nonveg' style='text-decoration:none;background:green; color:white; border-radius:2px;'>NonVeg Menu</a>");
            pw.println("<a href='logout' style='text-decoration:none;background:red; color:white; border-radius:2px;'>Logout</a>");


            pw.println("</center>");
            pw.println("</body></html>");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
