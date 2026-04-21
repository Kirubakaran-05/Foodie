package com.foodapp;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.*;

public class SpicegardenServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<String> menuItems = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_delivery", "root", "root05");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT item_name FROM menu");

            while (rs.next()) {
                menuItems.add(rs.getString("item_name"));
            }

            request.setAttribute("menuItems", menuItems);
            RequestDispatcher rd = request.getRequestDispatcher("menu.jsp");
            rd.forward(request, response);

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.html");
        }
    }
}