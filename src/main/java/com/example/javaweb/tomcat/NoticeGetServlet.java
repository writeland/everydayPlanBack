package com.example.javaweb.tomcat;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/notice-get")
public class NoticeGetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        ServletContext context = getServletContext();
        String notice = (String) context.getAttribute("notice");

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write(notice == null ? "暂无公告" : notice);
    }
}