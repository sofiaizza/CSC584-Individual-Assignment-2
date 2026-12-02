<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="container profile-container">

        <h1>♡ My Personal Profile ♡</h1>

        <div class="top-nav">
            <a href="index.html" class="nav-btn">Add Profile</a>
            <a href="StudentProfileServlet?action=view" class="nav-btn">View All Profiles</a>
        </div>

        <%
            String addedSuccess = (String) session.getAttribute("addedSuccess");
            if (addedSuccess != null) {
                session.removeAttribute("addedSuccess");
        %>
            <div class="alert-success">✓ <%= addedSuccess %></div>
        <%
            }
        %>

        <div class="profile-card">

            <div class="profile-icon">👤</div>

            <h2>${sessionScope.profile.name}</h2>

            <div class="profile-details">

                <div class="detail">
                    <span>Programme</span>
                    <p>${sessionScope.profile.programme}</p>
                </div>

                <div class="detail">
                    <span>Student ID</span>
                    <p>${sessionScope.profile.studentID}</p>
                </div>

                <div class="detail">
                    <span>Email Address</span>
                    <p>${sessionScope.profile.email}</p>
                </div>

                <div class="detail">
                    <span>Hobbies</span>
                    <p>${sessionScope.profile.hobbies}</p>
                </div>

                <div class="detail">
                    <span>About Me</span>
                    <p class="introduction">${sessionScope.profile.introduction}</p>
                </div>

            </div>

        </div>

    </div>

</body>
</html>