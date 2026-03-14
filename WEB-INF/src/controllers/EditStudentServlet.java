package controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import models.Student;

@WebServlet("/edit.do")
public class EditStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    Integer id = Integer.parseInt(request.getParameter("student_id"));
    String name = request.getParameter("name");
    Integer age = Integer.parseInt(request.getParameter("age"));
    String college = request.getParameter("college");
    Float marks = Float.parseFloat(request.getParameter("marks"));

    Student s = new Student();

    s.setStudentId(id);
    s.setName(name);
    s.setAge(age);
    s.setCollege(college);
    s.setMarks(marks);

    s.updateStudent();

    response.sendRedirect("show.do");
}
    
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Integer studentId = Integer.parseInt(request.getParameter("student_id"));

        Student s = new Student();
        s.setStudentId(studentId);

        s.fetchStudentInfo();

        request.setAttribute("student", s);

        request.getRequestDispatcher("update.jsp").forward(request, response);
    }
}