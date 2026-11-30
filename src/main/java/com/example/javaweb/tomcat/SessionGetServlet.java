package com.example.javaweb.tomcat;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/session-get")
public class SessionGetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        // 只获取已有 Session；不存在时返回 null
        HttpSession session = request.getSession(false);

        String username = null;
        if (session != null) {
            username = (String) session.getAttribute("username");
        }

        response.setContentType("text/plain;charset=UTF-8");

        if (username == null) {
            response.getWriter().write("Session 中没有姓名");
        } else {
            response.getWriter().write("Session 中的姓名：" + username);
        }
    }
}