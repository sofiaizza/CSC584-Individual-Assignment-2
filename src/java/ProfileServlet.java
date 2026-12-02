package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.ProfileBean;

@WebServlet("/StudentProfileServlet")
public class ProfileServlet extends HttpServlet {

    private static final String DB_URL =
            "jdbc:derby://localhost:1527/StudentProfilesDB;create=true";
    private static final String DB_USER = "app";
    private static final String DB_PASS = "app";

    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null || action.trim().isEmpty()) {
            action = "view";
        }

        try {
            if ("edit".equals(action)) {
                String idToEdit = request.getParameter("studentId");
                if (idToEdit != null && !idToEdit.trim().isEmpty()) {
                    ProfileBean target = getProfileById(idToEdit.trim());
                    if (target != null) {
                        request.setAttribute("editProfile", target);
                        request.getRequestDispatcher("editProfile.jsp").forward(request, response);
                        return;
                    }
                }
                request.setAttribute("message", "Profile not found for editing.");
                request.setAttribute("profiles", getAllProfiles());
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            } else if ("delete".equals(action)) {
                String idToDelete = request.getParameter("studentId");
                if (idToDelete != null && !idToDelete.trim().isEmpty()) {
                    deleteProfile(idToDelete.trim());
                    request.setAttribute("message", "Profile deleted successfully.");
                }
                request.setAttribute("profiles", getAllProfiles());
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            } else if ("search".equals(action)) {
                String keyword = request.getParameter("keyword");
                request.setAttribute("profiles", searchProfiles(keyword));
                request.setAttribute("keyword", keyword);
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            } else {
                request.setAttribute("profiles", getAllProfiles());
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException("Error accessing StudentProfilesDB: " + e.getMessage(), e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String studentIdParam = request.getParameter("studentId");
        String nameParam = request.getParameter("name");
        String programmeParam = request.getParameter("programme");
        String emailParam = request.getParameter("email");
        String hobbiesParam = request.getParameter("hobbies");
        String introParam = request.getParameter("introduction");

        ProfileBean profile = new ProfileBean();
        profile.setStudentID(studentIdParam != null ? studentIdParam.trim() : "");
        profile.setName(nameParam != null ? nameParam.trim() : "");
        profile.setProgramme(programmeParam != null ? programmeParam.trim() : "");
        profile.setEmail(emailParam != null ? emailParam.trim() : "");
        profile.setHobbies(hobbiesParam != null ? hobbiesParam.trim() : "");
        profile.setIntroduction(introParam != null ? introParam.trim() : "");

        try {
            if ("update".equals(action)) {
                updateProfile(profile);
                HttpSession session = request.getSession();
                session.setAttribute("profile", profile);
                request.setAttribute("message", "Profile updated successfully.");
                request.setAttribute("profiles", getAllProfiles());
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            } else {
                insertProfile(profile);
                HttpSession session = request.getSession();
                session.setAttribute("profile", profile);
                session.setAttribute("addedSuccess", "Your profile is successfully added!");
                response.sendRedirect("profile.jsp");
            }
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Failed to save profile: " + e.getMessage());
            if ("update".equals(action)) {
                request.setAttribute("editProfile", profile);
                request.getRequestDispatcher("editProfile.jsp").forward(request, response);
            } else {
                request.getRequestDispatcher("index.html").forward(request, response);
            }
        }
    }

    private void insertProfile(ProfileBean profile) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO PROFILE (studentID, name, programme, email, hobbies, introduction) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());
            ps.executeUpdate();
        }
    }

    private ProfileBean getProfileById(String studentId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT studentID, name, programme, email, hobbies, introduction "
                   + "FROM PROFILE WHERE studentID = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    private void updateProfile(ProfileBean profile) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE PROFILE SET name = ?, programme = ?, email = ?, hobbies = ?, introduction = ? "
                   + "WHERE studentID = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, profile.getName());
            ps.setString(2, profile.getProgramme());
            ps.setString(3, profile.getEmail());
            ps.setString(4, profile.getHobbies());
            ps.setString(5, profile.getIntroduction());
            ps.setString(6, profile.getStudentID());
            ps.executeUpdate();
        }
    }

    private List<ProfileBean> getAllProfiles() throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT studentID, name, programme, email, hobbies, introduction "
                   + "FROM PROFILE ORDER BY name ASC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    private List<ProfileBean> searchProfiles(String keyword) throws SQLException, ClassNotFoundException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllProfiles();
        }
        List<ProfileBean> list = new ArrayList<>();
        String pattern = "%" + keyword.trim().toLowerCase() + "%";
        String sql = "SELECT studentID, name, programme, email, hobbies, introduction "
                   + "FROM PROFILE WHERE LOWER(studentID) LIKE ? OR LOWER(name) LIKE ? "
                   + "ORDER BY name ASC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    private void deleteProfile(String studentId) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM PROFILE WHERE studentID = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.executeUpdate();
        }
    }

    private ProfileBean mapRow(ResultSet rs) throws SQLException {
        return new ProfileBean(
            rs.getString("studentID"),
            rs.getString("name"),
            rs.getString("programme"),
            rs.getString("email"),
            rs.getString("hobbies"),
            rs.getString("introduction")
        );
    }
}