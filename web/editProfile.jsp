<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.ProfileBean"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <%
        ProfileBean p = (ProfileBean) request.getAttribute("editProfile");
        if (p == null) {
            response.sendRedirect("StudentProfileServlet?action=view");
            return;
        }
    %>

    <div class="container">

        <h1>♡ Edit Profile ♡</h1>
        <p class="subtitle">✿ Update student details ✿</p>

        <div class="top-nav">
            <a href="index.html" class="nav-btn">Add Profile</a>
            <a href="StudentProfileServlet?action=view" class="nav-btn">View All Profiles</a>
        </div>

        <% String errorMessage = (String) request.getAttribute("errorMessage"); %>
        <% if (errorMessage != null) { %>
            <div class="alert-success" style="background: #FDECEC; color: #A8283A; border-color: #E58E9B;">
                <%= errorMessage %>
            </div>
        <% } %>

        <form action="StudentProfileServlet" method="post">
            <input type="hidden" name="action" value="update">

            <label for="studentId">Student ID</label>
            <input type="text" id="studentId" name="studentId"
                   value="<%= p.getStudentID() %>" readonly>

            <label for="name">Full Name</label>
            <input type="text" id="name" name="name"
                   value="<%= p.getName() %>" required>

            <label for="programme">Programme</label>
            <input type="text" id="programme" name="programme"
                   value="<%= p.getProgramme() %>" required>

            <label for="email">Email Address</label>
            <input type="email" id="email" name="email"
                   value="<%= p.getEmail() %>" required>

            <label for="hobbies">Hobbies</label>
            <input type="text" id="hobbies" name="hobbies"
                   value="<%= p.getHobbies() %>" required>

            <label for="introduction">Short Self-Introduction</label>
            <textarea id="introduction" name="introduction"
                      rows="5" required><%= p.getIntroduction() %></textarea>

            <button type="submit">Save Changes</button>
        </form>

    </div>

</body>
</html>