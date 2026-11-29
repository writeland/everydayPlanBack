package com.example.javaweb.jdbc;

import java.sql.*;
import java.util.Scanner;

public class LoginSafeDemo {
    public static void main(String[] args) throws SQLException {

        Scanner scan = new Scanner(System.in);
        System.out.println("请输入用户名:");
        String username = scan.nextLine();
        System.out.println("请输入密码");
        String password = scan.nextLine();

        String url = "jdbc:mysql://127.0.0.1:3306/javaweb_learning";
        String user = "root";
        String password1 = "74668961EBE675E5C62E100D6BA94F76BFCCB7418C61DCEF";

        Connection connection = DriverManager. getConnection(url, user, password1);
//        Statement statement = connection.createStatement();
//
//        String sql = "SELECT * FROM users WHERE username = '" + username + "' AND password = '"+ password +"'";
//        System.out.println("SQL语句为：" + sql);
//        ResultSet rs = statement.executeQuery(sql);
//        if(rs.next()) {
//            System.out.println("登录成功！");
//        }else {
//            System.out.println("输入的用户名或密码不正确！");
//        }
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        PreparedStatement preparedStatement= connection.prepareStatement(sql);
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, password);

        ResultSet rs = preparedStatement.executeQuery();
        if(rs.next()) {
            System.out.println("登录成功!");
        } else {
            System.out.println("用户名或密码有误！");
        }
        rs.close();
        preparedStatement.close();
        connection.close();
    }
}
