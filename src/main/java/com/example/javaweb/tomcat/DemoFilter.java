package com.example.javaweb.tomcat;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

@WebFilter("/hello-servlet")
public class DemoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

//        System.out.println("1. Filter：请求处理前");
//
//        // 把请求交给后续过滤器或目标 Servlet
//        chain.doFilter(request, response);
//
//        System.out.println("3. Filter：请求处理后");
        System.out.println("Filter：请求被拦截");

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("请求没有被放行");
    }
}