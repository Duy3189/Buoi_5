package vn.isotart.controller;

import vn.isotart.entity.Category;
import vn.isotart.entity.User;
import vn.isotart.service.CategoryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/category/*")
public class CategoryAdminController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        CategoryService service = new CategoryService(getServletContext());
        String path = req.getPathInfo();

        if (path == null || "/".equals(path)) {
            req.setAttribute("list", service.findAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/category/list.jsp").forward(req, resp);
            return;
        }

        if (path.startsWith("/edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Category category = service.findById(id);
            if (category != null) {
                req.setAttribute("category", category);
            }
            req.getRequestDispatcher("/WEB-INF/views/admin/category/form.jsp").forward(req, resp);
            return;
        }

        if (path.startsWith("/create")) {
            req.getRequestDispatcher("/WEB-INF/views/admin/category/form.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        CategoryService service = new CategoryService(getServletContext());
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            service.delete(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/admin/category");
            return;
        }

        Category c = new Category();
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) {
            c = service.findById(Integer.parseInt(id));
            if (c == null) {
                c = new Category();
            }
        }

        c.setCategoryname(req.getParameter("categoryname"));
        c.setCategorycode(req.getParameter("categorycode"));
        String statusParam = req.getParameter("status");
        c.setStatus(statusParam != null && ("on".equals(statusParam) || "true".equals(statusParam)));

        HttpSession session = req.getSession();
        User owner = (User) session.getAttribute("user");

        service.save(c, owner);
        resp.sendRedirect(req.getContextPath() + "/admin/category");
    }
}
