package com.example.javaweb.account.servlet;

import com.example.javaweb.account.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.security.GeneralSecurityException;

import com.example.javaweb.account.dao.AccountDao;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/account/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException, ServletException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 去掉用户名首尾的空白；密码不做自动修改
        if (username != null) {
            username = username.trim();
        }

        if (username == null || username.isEmpty()
                || password == null || password.isBlank()) {
            response.setContentType("text/plain;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("用户名和密码不能为空");
            return;
        }

        if (username.length() > 50) {
            response.setContentType("text/plain;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("用户名不能超过 50 个字符");
            return;
        }

//        response.setContentType("text/plain;charset=UTF-8");
//        response.getWriter().write("已收到注册请求，用户名：" + username);
        // 下一步将验证输入并保存用户
        try {
            // 1. 生成密码哈希
            String passwordHash = PasswordUtil.hash(password);

            // 2. 保存到数据库
            AccountDao accountDao = new AccountDao();
            int rows = accountDao.insert(username, passwordHash);

            // 3. 返回注册结果
            response.setContentType("text/plain;charset=UTF-8");

            if (rows == 1) {
                response.getWriter().write("注册成功！");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("注册失败，请重试");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            // MySQL 错误码 1062 表示唯一键重复
            if (e.getErrorCode() == 1062) {
                response.setContentType("text/plain;charset=UTF-8");
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                response.getWriter().write("用户名已存在，请更换用户名");
            } else {
                throw new ServletException("保存账户失败", e);
            }
        } catch (GeneralSecurityException | SQLException e) {
            throw new ServletException("注册处理失败", e);
        }

    }
}