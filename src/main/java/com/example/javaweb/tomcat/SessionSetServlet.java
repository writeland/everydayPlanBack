package com.example.javaweb.tomcat;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/session-set")
public class SessionSetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        // 获取当前 Session；不存在时创建一个
        HttpSession session = request.getSession();

        // 设置最大空闲时间，单位：秒
        session.setMaxInactiveInterval(60);

        // 将数据存到服务器端的 Session 中
        session.setAttribute("username", "小明");

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("已将姓名存入 Session");
    }
}