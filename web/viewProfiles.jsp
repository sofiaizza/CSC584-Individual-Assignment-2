<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, model.ProfileBean"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Student Profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="container wide-container">

        <h1>♡ Student Profiles Directory ♡</h1>

        <div class="top-nav">
            <a href="index.html" class="nav-btn">Add Profile</a>
            <a href="StudentProfileServlet?action=view" class="nav-btn active-nav">View All Profiles</a>
        </div>

        <% String message = (String) request.getAttribute("message"); %>
        <% if (message != null) { %>
            <div class="alert-success"><%= message %></div>
        <% } %>

        <!-- Search Form -->
        <form action="StudentProfileServlet" method="get" class="search-bar">
            <input type="hidden" name="action" value="search">
            <input type="text"
                   name="keyword"
                   value="<%= request.getAttribute("keyword") != null ? request.getAttribute("keyword") : "" %>"
                   placeholder="Search by Student ID or Name...">
            <button type="submit">Search</button>
            <a href="StudentProfileServlet?action=view" class="back-button">Reset</a>
        </form>

        <%
            List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
            if (profiles == null) {
                response.sendRedirect("StudentProfileServlet?action=view");
                return;
            }
        %>

        <div class="table-wrapper">
            <table class="profile-table">
                <thead>
                    <tr>
                        <th>Student ID</th>
                        <th>Full Name</th>
                        <th>Programme</th>
                        <th>Email</th>
                        <th>Hobbies</th>
                        <th>Introduction</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% if (profiles.isEmpty()) { %>
                        <tr>
                            <td colspan="7" style="text-align: center;">No profiles found.</td>
                        </tr>
                    <% } else {
                        for (ProfileBean p : profiles) { %>
                        <tr>
                            <td><%= p.getStudentID() %></td>
                            <td><strong><%= p.getName() %></strong></td>
                            <td><%= p.getProgramme() %></td>
                            <td><%= p.getEmail() %></td>
                            <td><%= p.getHobbies() %></td>
                            <td><%= p.getIntroduction() %></td>
                            <td>
                                <div class="action-buttons">
                                    <a href="StudentProfileServlet?action=edit&studentId=<%= p.getStudentID() %>"
                                       class="btn-action btn-edit">Edit</a>
                                    <a href="StudentProfileServlet?action=delete&studentId=<%= p.getStudentID() %>"
                                       class="btn-action btn-delete"
                                       onclick="return confirm('Delete profile for <%= p.getName() %>?');">Delete</a>
                                </div>
                            </td>
                        </tr>
                    <% }
                    } %>
                </tbody>
            </table>
        </div>

    </div>

</body>
</html>