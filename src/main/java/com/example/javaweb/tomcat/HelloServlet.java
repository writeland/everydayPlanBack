package com.example.javaweb.tomcat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet("/hello-servlet")
public class HelloServlet extends HttpServlet {

    // Servlet 的成员变量
    private final AtomicInteger count = new AtomicInteger(0);

    // 创建对象时执行
    public HelloServlet() {
        System.out.println("1. 创建 HelloServlet 对象");
    }

    // 初始化时执行
    @Override
    public void init() throws ServletException {
        super.init();
        System.out.println("2. 初始化 HelloServlet");
    }

    // 每次处理 GET 请求时执行
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {
        int currentCount = count.incrementAndGet();
        System.out.println("2. HelloServlet：处理请求");
        System.out.println("请求次数：" + currentCount);

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("请求次数：" + currentCount);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {
        System.out.println("收到了 POST 请求");
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("这是 POST 请求的响应");
    }

    // 容器正常销毁 Servlet 时执行
    @Override
    public void destroy() {
        System.out.println("4. 销毁 HelloServlet");
        super.destroy();
    }
}