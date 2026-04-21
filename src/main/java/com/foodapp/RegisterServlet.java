package com.foodapp;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

import com.foodapp.DBUtil;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        out.println("Received values:");
        out.println("Name: " + name);
        out.println("Email: " + email);
        out.println("Password: " + password);

        try (Connection conn = DBUtil.getConnection()) {
            if (conn == null) {
                out.println("Registration Failed: Could not connect to database.");
                return;
            }

            String query = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("Registration successful! Redirecting...");
                response.sendRedirect("login.html");
            } else {
                out.println("Registration Failed: No rows affected.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Registration Failed: " + e.getMessage());
        }
    }
}