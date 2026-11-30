package com.example.javaweb.tomcat;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/greeting")
public class GreetingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        // 从请求中获取名为 name 的参数
        String name = request.getParameter("name");

        // 没有提供姓名时，使用默认称呼
        if (name == null || name.isBlank()) {
            name = "同学";
        }

        // 将结果写入响应
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("你好，" + name + "！");
    }
}