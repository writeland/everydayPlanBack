package com.example.javaweb.jdbc;

import java.sql.*;

public class JdbcDemo {
    public static void main(String[] args) {

        // try-with-resources 会在代码块结束时自动关闭连接
        try (Connection connection = DBUtils.getConnection()) {
            Statement statement = connection.createStatement();

            String sql = "SELECT * FROM student";
            ResultSet result = statement.executeQuery(sql);
            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                int age = result.getInt("age");
                System.out.println(id + "-" + name + "-" + age);
            }
            statement.close();
            connection .close();
        } catch (SQLException e) {
            System.out.println("数据库连接失败：");
            e.printStackTrace();
        } finally {

        }
    }
}