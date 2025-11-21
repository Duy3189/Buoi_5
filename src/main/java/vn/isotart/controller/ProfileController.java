package vn.isotart.controller;

import vn.isotart.entity.User;
import vn.isotart.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.*;

@WebServlet("/profile")
@MultipartConfig
public class ProfileController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("username");
        
        if (username != null) {
            UserService service = new UserService(getServletContext());
            User user = service.findByUsername(username);
            if (user != null) {
                session.setAttribute("user", user);
            }
        }
        
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("username");

        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");

        Part file = req.getPart("image");
        String imagePath = null;

        if (file != null && file.getSize() > 0) {
            String realPath = req.getServletContext().getRealPath("/uploads");
            File folder = new File(realPath);
            if (!folder.exists()) folder.mkdirs();

            String fileName = username + "_" + file.getSubmittedFileName();
            File savedFile = new File(folder, fileName);

            file.write(savedFile.getAbsolutePath());

            imagePath = "/uploads/" + fileName;
        }

        UserService service = new UserService(getServletContext());
        session.setAttribute("user",
            service.updateProfile(username, fullname, phone, imagePath)
        );

        resp.sendRedirect(req.getContextPath() + "/profile?success=true");
    }
}
