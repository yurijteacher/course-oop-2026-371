package ua.com.kisit.unit11.repository;


import ua.com.kisit.unit11.config.ConnectionToDb;
import ua.com.kisit.unit11.enity.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository extends ConnectionToDb implements GeneralDao<Category> {

    Connection connection = null;

    public CategoryRepository() {
        this.connection = getConnection("jdbc:mysql://localhost:3306/course-oop-2026-371", "root", "root1234");
    }

    // Statement
    // PreparedStatement
    // CallableStatement

    @Override
    public List<Category> findAll() {

        List<Category> categories = new ArrayList<>();

        Statement statement = null;
        ResultSet resultSet = null;
        try {
           statement = connection.createStatement();
           resultSet = statement.executeQuery("select * from `category`");

           while (resultSet.next()){

               Category category = new Category();
               category.setId(resultSet.getLong("id"));
               category.setName(resultSet.getString("name"));
               category.setDescription(resultSet.getString("description"));
               category.setImage(resultSet.getString("image"));

               categories.add(category);
           }

           resultSet.close();
           statement.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(resultSet==null){
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }

            if(statement ==null){
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }


        return categories;
    }

    @Override
    public Category findById(Long id) {

        Category category = new Category();

        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            resultSet = statement.executeQuery("select * from `category` where id="+id);

            while (resultSet.next()){
                category.setId(resultSet.getLong("id"));
                category.setName(resultSet.getString("name"));
                category.setDescription(resultSet.getString("description"));
                category.setImage(resultSet.getString("image"));
            }
            resultSet.close();
            statement.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(resultSet==null){
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }

            if(statement ==null){
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return category;
    }

    @Override
    public void save(Category obj) {
        Statement statement = null;
        try {
            statement = connection.createStatement();
            statement.execute("INSERT INTO `category` (`name`, `description`, `image`) VALUES ('"+obj.getName()+"', '"+obj.getDescription()+"', '"+obj.getImage()+"');");

            statement.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(statement==null){
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }
            }
        }
    }

    @Override
    public void update(Category obj) {
        Statement statement = null;
        try {
            statement = connection.createStatement();
            statement.executeUpdate("UPDATE `category` SET `name` = '"+obj.getName()+"', `description` = '"+obj.getDescription()+"', `image` = '"+obj.getImage()+"' WHERE (`id` = "+obj.getId()+");");
                    statement.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(statement==null){
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }
            }
        }
    }

    @Override
    public void deleteById(Long id) {
        Statement statement = null;
        try {
            statement = connection.createStatement();
            statement.executeUpdate("DELETE FROM `category` WHERE (`id` = "+id+");");
            statement.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(statement==null){
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }
            }
        }
    }

    @Override
    public void deleteAll() {
        Statement statement = null;
        try {
            statement = connection.createStatement();
            statement.executeUpdate("DELETE FROM `category`");
            statement.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(statement==null){
                try {
                    statement.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }
            }
        }
    }
}
