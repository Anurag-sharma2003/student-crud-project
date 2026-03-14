<%@ page import="models.Student" %>

    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Document</title>
    </head>

    <body>
        <h1>Save Student</h1>

        <hr>

        <a href="show.do">Show Records</a>

        <hr>

        <% Student s=(Student)request.getAttribute("student"); %>

            <form action="edit.do" method="post">
                <input type="hidden" name="student_id" value="<%= s.getStudentId() %>">
                <input type="text" name="name" value="<%= s.getName() %>" placeholder="Enter Your Name"><br><br>
                <input type="number" name="age" value="<%= s.getAge() %>" placeholder="Enter Your Age"><br><br>
                <input type="text" name="college" value="<%= s.getCollege() %>"
                    placeholder="Enter Your College"><br><br>
                <input type="text" name="marks" value="<%= s.getMarks() %>" placeholder="Enter Your Marks"><br><br>

                <input type="submit" value="Update">
            </form>
    </body>

    </html>