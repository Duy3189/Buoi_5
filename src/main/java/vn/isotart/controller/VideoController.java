package vn.isotart.controller;

import vn.isotart.service.VideoService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/videos")
public class VideoController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String q = req.getParameter("q");
        VideoService service = new VideoService(getServletContext());

        req.setAttribute("list", service.search(q));
        req.getRequestDispatcher("/WEB-INF/views/videos.jsp").forward(req, resp);
    }
}
