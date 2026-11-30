package com.example.javaweb.tomcat;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/cookie-demo")
public class CookieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        response.setContentType("text/plain;charset=UTF-8");
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie item : cookies) {
                if ("visit".equals(item.getName())) {
                    System.out.println("收到的 visit Cookie：" + item.getValue());
                }
            }
        }

        // 创建一个名称为 visit、值为 hello 的 Cookie
        Cookie cookie = new Cookie("visit", "hello");

        // 让该 Cookie 对当前 Web 应用的路径生效
        String contextPath = request.getContextPath();
        cookie.setPath(contextPath.isEmpty() ? "/" : contextPath);
        cookie.setMaxAge(60);
        // 将 Cookie 放入响应，交给浏览器
        response.addCookie(cookie);

        response.getWriter().write("服务器已发送 Cookie");
    }
}