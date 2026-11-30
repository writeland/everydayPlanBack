package com.example.javaweb.tomcat;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/delete-cookie")
public class DeleteCookieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        Cookie cookie = new Cookie("visit", "");

        // 路径要与创建时一致
        cookie.setPath("/");

        // 通知浏览器立即删除
        cookie.setMaxAge(0);

        response.addCookie(cookie);

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("已发送删除 Cookie 的指令");
    }
}