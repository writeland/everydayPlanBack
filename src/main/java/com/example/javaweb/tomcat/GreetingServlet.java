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
        String age = request.getParameter("age");
        response.setContentType("text/plain;charset=UTF-8");
        // 没有提供姓名时，使用默认称呼
        if (name == null || name.isBlank()) {
            name = "同学";
        }

        if (age == null || age.isBlank()) {
//          设置状态码 400 代表请求体有误
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("请提供年龄");
            return;
        }

        System.out.println("请求方法：" + request.getMethod());
        System.out.println("请求路径：" + request.getRequestURI());
        System.out.println("查询字符串：" + request.getQueryString());

        // 将结果写入响应
        response.getWriter().write("你好，" + name + "！你的年龄是：" + age);
    }
}