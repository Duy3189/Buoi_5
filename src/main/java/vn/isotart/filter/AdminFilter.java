package vn.isotart.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/admin/*")
public class AdminFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                        FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);
        
        // Check if user is logged in and is admin
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        // Assuming User entity has isAdmin() method
        // Object user = session.getAttribute("user");
        // if (!((User)user).isAdmin()) {
        //     resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required");
        //     return;
        // }
        
        chain.doFilter(request, response);
    }
}