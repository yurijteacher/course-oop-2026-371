package ua.com.kisit.unit11.repository;

import ua.com.kisit.unit11.config.ConnectionToDb;
import ua.com.kisit.unit11.enity.User;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepository extends ConnectionToDb implements GeneralDao<User> {

    Connection connection = null;

    public UserRepository() {
        this.connection = getConnection("jdbc:mysql://localhost:3306/course-oop-2026-371", "root", "root1234");
    }

    @Override
    public List<User> findAll() {

        List<User> users = new ArrayList<>();

        CallableStatement callableStatement = null;
        ResultSet rs = null;
        String sql = "{call findUsers()}";


         try {
            callableStatement = connection.prepareCall(sql);
            rs = callableStatement.executeQuery();

             while (rs.next()){
                 User user = new User();
                 user.setId(rs.getLong("id"));
                 user.setLogin(rs.getString("login"));
                 user.setPassword(rs.getString("password"));
                 users.add(user);
             }

             rs.close();
             callableStatement.close();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

             if(rs == null){
                 try {
                     rs.close();
                 } catch (SQLException e) {
                     throw new RuntimeException(e);
                 }
             }

             if(callableStatement == null){
                 try {
                     callableStatement.close();
                 } catch (SQLException e) {

                 }
             }


         }


        return users;
    }

    @Override
    public User findById(Long id) {
        return null;
    }

    @Override
    public void save(User obj) {

        CallableStatement callableStatement = null;

        String sql  = "{call save(?,?)}";
        try {
            callableStatement = connection.prepareCall(sql);
            callableStatement.setString(1, obj.getLogin());
            callableStatement.setString(2, obj.getPassword());
            callableStatement.execute();

            callableStatement.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public void update(User obj) {

    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public void deleteAll() {

    }
}
