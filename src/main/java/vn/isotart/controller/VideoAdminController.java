package vn.isotart.controller;

import vn.isotart.entity.Video;
import vn.isotart.entity.Category;
import vn.isotart.service.VideoService;
import vn.isotart.service.CategoryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;

@WebServlet("/admin/video/*")
@MultipartConfig(maxFileSize = 10485760) // 10MB
public class VideoAdminController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        VideoService videoService = new VideoService(getServletContext());
        CategoryService categoryService = new CategoryService(getServletContext());
        String path = req.getPathInfo();

        if (path == null || "/".equals(path)) {
            String q = req.getParameter("q");
            if (q != null && !q.trim().isEmpty()) {
                req.setAttribute("list", videoService.search(q));
                req.setAttribute("searchQuery", q);
            } else {
                req.setAttribute("list", videoService.findAll());
            }
            req.getRequestDispatcher("/WEB-INF/views/admin/video/list.jsp").forward(req, resp);
            return;
        }

        if (path.startsWith("/edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Video video = videoService.findById(id);
            if (video != null) {
                req.setAttribute("video", video);
            }
            req.setAttribute("categories", categoryService.findAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/video/form.jsp").forward(req, resp);
            return;
        }

        if (path.startsWith("/create")) {
            req.setAttribute("categories", categoryService.findAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/video/form.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        VideoService videoService = new VideoService(getServletContext());
        CategoryService categoryService = new CategoryService(getServletContext());
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            videoService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/video");
            return;
        }

        Video video = new Video();
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) {
            video = videoService.findById(Integer.parseInt(id));
            if (video == null) {
                video = new Video();
            }
        }

        video.setTitle(req.getParameter("title"));
        video.setDescription(req.getParameter("description"));
        
        String statusParam = req.getParameter("active");
        video.setActive(statusParam != null && ("on".equals(statusParam) || "true".equals(statusParam)));

        // Handle poster upload
        Part filePart = req.getPart("poster");
        if (filePart != null && filePart.getSize() > 0) {
            String realPath = req.getServletContext().getRealPath("/uploads");
            File folder = new File(realPath);
            if (!folder.exists()) folder.mkdirs();

            String fileName = "video_" + System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            File savedFile = new File(folder, fileName);
            filePart.write(savedFile.getAbsolutePath());
            video.setPoster("/uploads/" + fileName);
        }

        // Set category
        String categoryId = req.getParameter("categoryId");
        if (categoryId != null && !categoryId.isEmpty()) {
            Category category = categoryService.findById(Integer.parseInt(categoryId));
            video.setCategory(category);
        }

        videoService.save(video);
        resp.sendRedirect(req.getContextPath() + "/admin/video");
    }
}



