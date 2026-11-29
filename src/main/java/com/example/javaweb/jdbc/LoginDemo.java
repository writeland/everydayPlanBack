package com.example.javaweb.jdbc;

import java.sql.*;
import java.util.Scanner;

public class LoginDemo {
    public static void main(String[] args) throws SQLException {

        Scanner scan = new Scanner(System.in);
        System.out.println("请输入用户名:");
        String username = scan.nextLine();
        System.out.println("请输入密码");
        String password = scan.nextLine();

        Connection connection = DBUtils.getConnection();
        Statement statement = connection.createStatement();

        String sql = "SELECT * FROM users WHERE username = '" + username + "' AND password = '"+ password +"'";
        System.out.println("SQL语句为：" + sql);
        ResultSet rs = statement.executeQuery(sql);
        if(rs.next()) {
            System.out.println("登录成功！");
        }else {
            System.out.println("输入的用户名或密码不正确！");
        }

        rs.close();
        statement.close();
        connection.close();
    }
}
