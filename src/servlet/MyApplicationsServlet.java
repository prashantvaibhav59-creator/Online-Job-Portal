
package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.ApplicationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-applications")
public class MyApplicationsServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;

    @Override
    public void init() {
        applicationDAO = new ApplicationDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/pages/login.html"
            );
            return;
        }

        int userId = Integer.parseInt(
            session.getAttribute("userId").toString()
        );

        try {
            List<String[]> applications =
                applicationDAO.getApplicationsByUserId(userId);

            request.setAttribute("applications", applications);

            request.getRequestDispatcher(
                "/pages/my-applications.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                "Unable to load your applications.", e
            );
        }
    }
}
