package com.example.javaweb.account.servlet;

import com.example.javaweb.account.dao.AccountDao;
import com.example.javaweb.account.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.SQLException;

@WebServlet("/account/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/plain;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username != null) {
            username = username.trim();
        }

        if (username == null || username.isEmpty()
                || password == null || password.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("请输入用户名和密码");
            return;
        }

        try {
            AccountDao accountDao = new AccountDao();

            // 根据用户名查询注册时保存的密码哈希
            String storedHash = accountDao.findPasswordHashByUsername(username);

            // 用户不存在，或密码验证失败
            if (storedHash == null || !PasswordUtil.verify(password, storedHash)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("用户名或密码错误");
                return;
            }

            // 登录前如果已有 Session，更新它的标识
            if (request.getSession(false) != null) {
                request.changeSessionId();
            }

// 获取或创建 Session，保存登录状态
            request.getSession().setAttribute("accountUsername", username);

//            System.out.println("Session 中的用户名："
//                    + request.getSession().getAttribute("accountUsername"));

            response.getWriter().write("登录成功，欢迎：" + username);

        } catch (SQLException | GeneralSecurityException e) {
            throw new ServletException("登录处理失败", e);
        }
    }
}