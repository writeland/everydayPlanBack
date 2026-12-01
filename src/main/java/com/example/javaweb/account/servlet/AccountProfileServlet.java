package com.example.javaweb.account.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/account/profile")
public class AccountProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);
        String username = (String) session.getAttribute("accountUsername");

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("欢迎来到个人中心：" + username);
    }
}