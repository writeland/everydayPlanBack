package com.example.javaweb.tomcat;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

//        String message = (String) request.getAttribute("message");
//
//        response.setContentType("text/plain;charset=UTF-8");
//        response.getWriter().write(message == null ? "没有收到消息" : message);
        String name = request.getParameter("name");

        response.setContentType("text/plain;charset=UTF-8");

        if (name == null || name.isBlank()) {
            response.getWriter().write("没有收到姓名");
        } else {
            response.getWriter().write("你好，" + name + "！");
        }
    }
}