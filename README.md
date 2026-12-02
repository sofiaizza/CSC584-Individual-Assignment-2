# CSC584 – Individual Assignment 2: Profile Management System

## Student Information
* **Name:** Sofia Izza Binti Salman
* **Student ID:** 2026132319
* **Group:** CS2404C

---

## Project Description
Built as a continuation of CSC584 Individual Assignment 1, this project expands the personal profile web application into a full Model-View-Controller (MVC) CRUD system using Java Servlets, JSP, JavaBeans (ProfileBean), GlassFish Server 4.1.1, and Apache Derby (StudentProfilesDB). It adds persistent database storage, search by Student ID or Name, profile editing/updating, profile deletion, and updated UI styling

---

## Tech Stack & Project Structure
## MVC Structure
| Component | Files |
|---|---|
| Model | `ProfileBean.java`|
| View | `index.html`, `profile.jsp`, `viewProfiles.jsp`, `editProfile.jsp`, `css/style.css` |
| Controller | `ProfileServlet.java` (/StudentProfileServlet) |
---

## Implemented Features
* **Create Profile (`index.html` → `StudentProfileServlet` → `profile.jsp`):** Collects student details (Student ID, Full Name, Programme, Email, Hobbies, and Self-Introduction), stores them in Apache Derby, and displays a green-bordered confirmation banner upon submission.
* **View All Profiles (`viewProfiles.jsp`):** Retrieves and displays all saved student profiles in a structured directory table sorted alphabetically by name, with top navigation controls for quick switching between pages.
* **Search Profiles:** Filters student records in real time by matching keywords against **Student ID** or **Full Name**.
* **Edit & Update Profile (`editProfile.jsp`):** Pre-fills an existing student's record (keeping Student ID read-only as the primary key) and updates changes directly in the database.
* **Delete Profile:** Removes a selected profile from the database with a confirmation prompt and status feedback banner.

---

## Technologies Used
* **Frontend:** HTML5, CSS3, JSP
* **Backend:** Java Servlets, JavaBeans
* **Database:** Apache Derby
* **Backend:** Java Servlets, JavaBeans
* **Database:** Apache Derby
* **Application Server:** GlassFish Server 4.1.1 (NetBeans IDE)

## Screenshoots
Add Profile Form:

![Add Profile](screenshots/addProfile.jpeg)

Profile Saved:

![Profile Saved](screenshots/profileConfirmation.jpeg)

View All Profiles:

![View Profiles](screenshots/viewAllProfile.jpeg)

Search Profile:

![Search](screenshots/search.jpeg)

Edit Profile:

![Edit](screenshots/edit.jpeg)

Delete Profile:

![Delete](screenshots/delete.jpeg)
