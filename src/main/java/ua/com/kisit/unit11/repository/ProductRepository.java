package ua.com.kisit.unit11.repository;

import ua.com.kisit.unit11.config.ConnectionToDb;
import ua.com.kisit.unit11.enity.Category;
import ua.com.kisit.unit11.enity.Product;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository extends ConnectionToDb implements GeneralDao<Product> {

    Connection connection = null;

    public ProductRepository() {
        this.connection = getConnection("jdbc:mysql://localhost:3306/course-oop-2026-371", "root", "root1234");
    }

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();

        PreparedStatement ps = null;
        ResultSet resultSet = null;
        try {
            ps = connection.prepareStatement("select * from `products`");
            resultSet = ps.executeQuery();

            while (resultSet.next()){
                Product product = new Product();
                product.setId(resultSet.getLong("id"));
                product.setName(resultSet.getString("name"));
                product.setDescription(resultSet.getString("description"));
                product.setImage(resultSet.getString("image"));
                product.setPrice(resultSet.getDouble("price"));

                CategoryRepository categoryRepository = new CategoryRepository();
                Category category = categoryRepository.findById((long) resultSet.getInt("category_id"));

                product.setCategory(category);

                products.add(product);
            }

            resultSet.close();
            ps.close();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

            if(resultSet == null){
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if(ps == null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }

        }


        return products;
    }

    @Override
    public Product findById(Long id) {
        Product product = new Product();

        PreparedStatement ps = null;
        ResultSet resultSet = null;
        try {
            ps = connection.prepareStatement("select * from `products` where id=?");
            ps.setLong(1,id);

            resultSet = ps.executeQuery();

            while (resultSet.next()) {

                product.setId(resultSet.getLong("id"));
                product.setName(resultSet.getString("name"));
                product.setDescription(resultSet.getString("description"));
                product.setImage(resultSet.getString("image"));
                product.setPrice(resultSet.getDouble("price"));

                CategoryRepository categoryRepository = new CategoryRepository();
                Category category = categoryRepository.findById((long) resultSet.getInt("category_id"));

                product.setCategory(category);


            }

            resultSet.close();
            ps.close();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

            if (resultSet == null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (ps == null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return product;
    }

    @Override
    public void save(Product obj) {
        PreparedStatement ps = null;

        String sql = "INSERT INTO `products` (`name`, `description`, `image`, `price`, `category_id`) VALUES (?, ?, ?, ?, ?);";


        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, obj.getName());
            ps.setString(2, obj.getDescription());
            ps.setString(3, obj.getImage());
            ps.setBigDecimal(4, new BigDecimal(obj.getPrice()));
            ps.setLong(5, obj.getCategory().getId());
            ps.execute();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(ps==null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public void update(Product obj) {

        String sql = "UPDATE `products` SET `name` = ?, `description` = ?, `image` = ?, `price` = ?, `category_id` = ? WHERE `id` = ?;";

        PreparedStatement ps = null;

        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, obj.getName());
            ps.setString(2, obj.getDescription());
            ps.setString(3, obj.getImage());
            ps.setBigDecimal(4, new BigDecimal(obj.getPrice()));
            ps.setLong(5, obj.getCategory().getId());
            ps.setLong(6, obj.getId());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(ps==null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

    }

    @Override
    public void deleteById(Long id) {

        String sql = "DELETE FROM `products` WHERE `id` = ?;";

        PreparedStatement ps = null;

        try {
            ps = connection.prepareStatement(sql);
            ps.setLong(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(ps==null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM `products`;";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(ps==null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    // save
    // update
    // deleteId
    // deleteAll
    // select
    // selectById

}
