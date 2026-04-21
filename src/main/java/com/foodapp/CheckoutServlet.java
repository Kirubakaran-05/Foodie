package com.foodapp;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class CheckoutServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    
    String name = request.getParameter("fullname");
    String address = request.getParameter("address");
    String city = request.getParameter("city");
    String pincode = request.getParameter("pincode");
    String phone = request.getParameter("phone");
    String paymentMethod = request.getParameter("paymentMethod");

    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
      Connection conn = DriverManager.getConnection(
          "jdbc:mysql://localhost:3306/food_delivery", "root", "root05");

      // Add current date and time
      Timestamp orderDate = new Timestamp(System.currentTimeMillis());

      String sql = "INSERT INTO orders (name, address, city, pincode, phone, payment_method, order_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
      PreparedStatement stmt = conn.prepareStatement(sql);
      stmt.setString(1, name);
      stmt.setString(2, address);
      stmt.setString(3, city);
      stmt.setString(4, pincode);
      stmt.setString(5, phone);
      stmt.setString(6, paymentMethod);
      stmt.setTimestamp(7, orderDate);  // Setting the order date
      
      stmt.executeUpdate();
      conn.close();

      // Redirect to confirmation page
      response.sendRedirect("order-confirmation.html");

    } catch (Exception e) {
      e.printStackTrace();
      response.getWriter().println("Error saving order: " + e.getMessage());
    }
  }
}