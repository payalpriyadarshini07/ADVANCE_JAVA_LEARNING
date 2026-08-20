package controller;

import dao.LoginService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException, IOException {
        // Get login details
        String regd_no = req.getParameter("regd_no");
        String email = req.getParameter("email");

        System.out.println("Login Attempt");
        System.out.println("Registration No: " + regd_no);
        System.out.println("Email: " + email);

        // Create LoginService object
        LoginService service = new LoginService();

        // Check login
        boolean result = service.login(regd_no, email);

        if (result) {

            System.out.println("Login Successful!");

            // Login successful → Home page
            resp.sendRedirect("index.html");

        } else {

            System.out.println("Login Failed!");

            resp.setContentType("text/html");

            resp.getWriter().println(
                    "<script>" +
                            "alert('Invalid Registration Number or Email!');" +
                            "window.location='login.html';" +
                            "</script>"
            );
        }
    }
}