package com.example.javaweb.account.dao;

import com.example.javaweb.jdbc.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccountDao {

    /**
     * 保存一个新账户。
     *
     * @return 数据库中新增的行数
     */
    public int insert(String username, String passwordHash)
            throws SQLException {

        String sql = "INSERT INTO account (username, password_hash) VALUES (?, ?)";

        // 显式指定学习数据库，不依赖本地配置中的默认库
        try (Connection connection = DBUtils.getConnection("javaweb_learning");
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, passwordHash);

            return statement.executeUpdate();
        }
    }
    /**
     * 根据用户名查询密码哈希。
     *
     * @return 找到时返回密码哈希；用户不存在时返回 null
     */
    public String findPasswordHashByUsername(String username)
            throws SQLException {

        String sql = "SELECT password_hash FROM account WHERE username = ?";

        try (Connection connection = DBUtils.getConnection("javaweb_learning");
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (java.sql.ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("password_hash");
                }

                return null;
            }
        }
    }
}