package com.foodapp;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

import com.foodapp.DBUtil;

public class OrderServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String orderedItems = request.getParameter("orderedItems");
        String totalAmount = request.getParameter("totalAmount");
     

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        try (Connection conn = DBUtil.getConnection()) {
            String query = "INSERT INTO orders (email, items, total, ) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, orderedItems);
            ps.setDouble(3, Double.parseDouble(totalAmount));
           
            ps.executeUpdate();
            response.sendRedirect("order-confirmation.html");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Order Failed.");
        }
    }
}