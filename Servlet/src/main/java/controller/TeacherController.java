package controller;

import dao.TeacherService;
import entity.Teacher;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/teacher")
public class TeacherController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("Teacher registration button clicked!");

        int teacher_id =
                Integer.parseInt(req.getParameter("teacher_id"));

        String teacher_name =
                req.getParameter("teacher_name");

        String subject =
                req.getParameter("subject");

        System.out.println("Teacher ID: " + teacher_id);
        System.out.println("Teacher Name: " + teacher_name);
        System.out.println("Subject: " + subject);

        Teacher teacher = new Teacher();

        teacher.setTeacher_id(teacher_id);
        teacher.setTeacher_name(teacher_name);
        teacher.setSubject(subject);

        TeacherService service = new TeacherService();

        int result = service.register(teacher);

        resp.setContentType("text/html");

        if (result > 0) {

            resp.getWriter().println(
                    "<h1>Teacher Registration Successful!</h1>"
            );

            resp.getWriter().println(
                    "<p>ID: " + teacher_id + "</p>"
            );

            resp.getWriter().println(
                    "<p>Name: " + teacher_name + "</p>"
            );

            resp.getWriter().println(
                    "<p>Subject: " + subject + "</p>"
            );

        } else {

            resp.getWriter().println(
                    "<h1>Teacher Registration Failed!</h1>"
            );
        }
    }
}