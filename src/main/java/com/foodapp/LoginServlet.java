package com.foodapp;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try (Connection conn = DBUtil.getConnection()) {

            // First, check if the email exists
            String emailQuery = "SELECT password FROM users WHERE email=?";
            PreparedStatement ps = conn.prepareStatement(emailQuery);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");

                if (storedPassword.equals(password)) {
                    // Login successful
                    HttpSession session = request.getSession();
                    session.setAttribute("email", email);
                    response.sendRedirect("index.html");
                } else {
                    // Password incorrect
                    response.getWriter().println("Invalid password");
                }
            } else {
                // Email not found → user not registered
                response.getWriter().println("User not found. Please signup.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Login Error");
        }
    }
}
