package com.example.javaweb.tomcat;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/user/*")
public class LoginFilter implements Filter {

    @Override
    public void init(jakarta.servlet.FilterConfig filterConfig)
            throws ServletException {
        System.out.println("LoginFilter 初始化");
    }

    @Override
    public void destroy() {
        System.out.println("LoginFilter 销毁");
    }
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {
        System.out.println("LoginFilter 处理请求");

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // 只获取已有 Session，不为未登录请求创建 Session
        HttpSession session = httpRequest.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            httpResponse.setContentType("text/plain;charset=UTF-8");
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.getWriter().write("请先登录");
            return;
        }

        // 有用户名，继续访问个人中心
        chain.doFilter(request, response);
    }
}