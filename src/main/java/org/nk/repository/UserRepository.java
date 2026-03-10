package org.nk.repository;

import org.nk.database.DataBaseManager;
import org.nk.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    public void addUser(User user) throws Exception {

        Connection connection = DataBaseManager.getConnection();

        String query = "INSERT INTO users(user_id,user_name,email,mobile_number) VALUES(?,?,?,?)";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setLong(1, user.getUserId());
        preparedStatement.setString(2, user.getUserName());
        preparedStatement.setString(3, user.getEmail());
        preparedStatement.setString(4, user.getMobileNumber());

        preparedStatement.executeUpdate();
    }


    public List<User> getUser(String email) throws Exception {

        Connection connection = DataBaseManager.getConnection();

        String query;
        PreparedStatement preparedStatement;

        if (email != null && !email.isBlank()) {
            query = "SELECT * FROM users WHERE email = ?";
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
        } else {
            query = "SELECT * FROM users";
            preparedStatement = connection.prepareStatement(query);
        }

        ResultSet resultSet = preparedStatement.executeQuery();

        List<User> users = new ArrayList<>();

        while (resultSet.next()) {

            String userName = resultSet.getString("user_name");
            String userEmail = resultSet.getString("email");
            String mobile = resultSet.getString("mobile_number");

            User user = new User(userName, userEmail, mobile);

            users.add(user);
        }

        return users;
    }
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        try{
            List<User> users = userRepository.getUser(null);
            System.out.println(users);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}