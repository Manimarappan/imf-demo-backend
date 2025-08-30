package com.example.dao;

import java.sql.*;
import java.util.*;
import com.example.model.User;

public class UserDAO {
    public List<User> getAllUsers() throws Exception {
        List<User> list = new ArrayList<>();
        Class.forName("com.mysql.cj.jdbc.Driver");
        // NOTE: update DB URL/username/password as needed
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/imf?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
                "root",
                "1234567890"
        );


        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT id, name, email FROM users");

        while(rs.next()) {
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setName(rs.getString("name"));
            u.setEmail(rs.getString("email"));
            list.add(u);
        }
        rs.close();
        st.close();
        con.close();
        return list;
    }
}
