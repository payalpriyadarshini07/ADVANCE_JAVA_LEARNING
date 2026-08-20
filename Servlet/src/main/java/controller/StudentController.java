package controller;

import dao.StudentService;
import entity.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class StudentController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("Register button clicked!");


        int id = Integer.parseInt(req.getParameter("id"));

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String regd_no = req.getParameter("regd_no");
        String domain = req.getParameter("domain");
        String institute = req.getParameter("institute");


        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Registration No: " + regd_no);
        System.out.println("Domain: " + domain);
        System.out.println("Institute: " + institute);


        Student student = new Student();

        student.setId(id);
        student.setName(name);
        student.setEmail(email);
        student.setRegd_no(regd_no);
        student.setDomain(domain);
        student.setInstitute(institute);


        StudentService service = new StudentService();


        int result = service.register(student);


        if (result > 0) {

            System.out.println("Registration Successful!");


            resp.sendRedirect("login.html");

        } else {

            resp.setContentType("text/html");

            resp.getWriter().println(
                    "<html>" +
                            "<head>" +
                            "<title>Registration Failed</title>" +
                            "</head>" +

                            "<body>" +

                            "<h1>Registration Failed!</h1>" +

                            "<p>Please try again.</p>" +

                            "<a href='register.html'>Back to Registration</a>" +

                            "</body>" +

                            "</html>"
            );
        }
    }
}