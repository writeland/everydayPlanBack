package com.example.javaweb.tomcat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/greeting")
public class GreetingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException, ServletException {

        // 从请求中获取名为 name 的参数
        String name = request.getParameter("name");
        String ageText = request.getParameter("age");
//      获取同名参数的多个值
        String[] courses = request.getParameterValues("course");

        response.setContentType("text/plain;charset=UTF-8");
        // 没有提供姓名时，使用默认称呼
        if (name == null || name.isBlank()) {
            name = "同学";
        }

        response.setContentType("text/plain;charset=UTF-8");

        if (name == null || name.isBlank()) {
            name = "同学";
        }

// 第一步：检查是否提供了年龄
        if (ageText == null || ageText.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("请提供年龄");
            return;
        }

// 第二步：检查能否转换成整数
        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("年龄必须是整数");
            return;
        }

// 第三步：检查数值范围
        if (age < 0 || age > 120) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("年龄必须在 0 到 120 之间");
            return;
        }

// 所有检查通过后返回结果
//        response.getWriter().write("你好，" + name + "！你的年龄是：" + age);
//        if (courses != null) {
//            for (String course : courses) {
//                System.out.println("选择的课程：" + course);
//            }
//        }

//        System.out.println("请求方法：" + request.getMethod());
//        System.out.println("请求路径：" + request.getRequestURI());
//        System.out.println("查询字符串：" + request.getQueryString());

//        请求转发
        String message = "你好，" + name + "！你的年龄是：" + age;

// 将结果存入本次请求
        request.setAttribute("message", message);

// 在服务器内部转发给 /result
//        request.getRequestDispatcher("/result").forward(request, response);
// 重定向新的路径网址 会产生两次请求 同时会改变页面的路径
//        response.sendRedirect(request.getContextPath() + "/result");
        String encodedName = java.net.URLEncoder.encode(
                name, java.nio.charset.StandardCharsets.UTF_8
        );

        response.sendRedirect(
                request.getContextPath() + "/result?name=" + encodedName
        );
        return;
    }
}