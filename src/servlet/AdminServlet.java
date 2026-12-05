package servlet;

import java.io.IOException;

import admin.AdminService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-login")
public class AdminServlet extends HttpServlet {

    private AdminService adminService;

    @Override
    public void init() {
        adminService = new AdminService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {
            response.sendRedirect(
                request.getContextPath() + "/pages/login.html?error=1");
            return;
        }

        if (adminService.adminLogin(email.trim(), password)) {

            HttpSession session = request.getSession(true);
            session.setAttribute("adminAuthenticated", true);
            session.setAttribute("userRole", "ADMIN");

            response.sendRedirect(
                request.getContextPath() + "/pages/admin-dashboard.html");

        } else {
            response.sendRedirect(
                request.getContextPath() + "/pages/login.html?error=1");
        }
    }
}