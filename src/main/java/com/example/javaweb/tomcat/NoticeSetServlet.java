package com.example.javaweb.tomcat;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/notice-set")
public class NoticeSetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        ServletContext context = getServletContext();
        context.setAttribute("notice", "欢迎学习 JavaWeb！");

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("公告已设置");
    }
}