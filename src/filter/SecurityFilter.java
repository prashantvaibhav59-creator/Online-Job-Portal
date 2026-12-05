
package filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SecurityFilter implements Filter {

    @Override
    public void doFilter(
            jakarta.servlet.ServletRequest request,
            jakarta.servlet.ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        System.out.println("SECURITY FILTER IS RUNNING");

        // Allow access only to authenticated administrators
        if (session != null
                && Boolean.TRUE.equals(
                    session.getAttribute("adminAuthenticated"))) {

            chain.doFilter(request, response);

        } else {
            res.sendRedirect(
                req.getContextPath() + "/pages/login.html?error=unauthorized"
            );
        }
    }
}
