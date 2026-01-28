package pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import DAO.OrdersDaoImpl;
import DAO.VegDaoImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.Food;
import pojo.Orders;

@WebServlet("/Orders")
public class OrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("index.html");
            return;
        }

        String username = (String) session.getAttribute("username");

       
        String[] dishes = request.getParameterValues("dish");

        try {
            OrdersDaoImpl ordersDao = new OrdersDaoImpl();
            VegDaoImpl dao = new VegDaoImpl();

       
//                                   dishes.length > 0
            if (dishes != null ) {
            	pw.println("<Center");
                pw.println("<h2>Order Successful...</h2>");
                pw.println("<h3>Customer : " + username + "</h3>");
                pw.println("<table border='5' cellspacing='0' cellpadding='35'>");
                pw.println("<tr><th>Dish</th><th>Price</th><th>Order ID</th></tr>");

                double total = 0;

                for (String dish : dishes) {

                   
                    Food food = dao.getFoodByName(dish);
                    double price = food.getPrice();
                      
                    Orders order = new Orders(username, dish, price);
                    int orderId = ordersDao.placeOrder(order);

                    pw.println("<tr>");
                    pw.println("<td>" + dish + "</td>");
                    pw.println("<td>" + price + "</td>");
                    pw.println("<td>" + orderId + "</td>");
                    pw.println("</tr>");

                    total=total+ price;
                }

                pw.println("<tr>");
                pw.println("<td><b>Total</b></td>");
                pw.println("<td colspan='2'><b>" + total + "</b></td>");
                pw.println("</tr>");
                pw.println("</table>");
        

            } else {
                pw.println("<p>No dishes selected</p>");
            }

            pw.println("<br><a href='menu.html' style='text-decoration:none;background:red; color:white; border-radius:2px;'>Order Again ?</a>");
         
            pw.println("<a href='logout' style='text-decoration:none;background:red; color:white; border-radius:2px;'>Logout</a>");

        	pw.println("</Center");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            pw.println("<p>Error while placing order</p>");
        }
    }
}
