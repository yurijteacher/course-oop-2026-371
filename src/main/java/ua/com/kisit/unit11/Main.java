package ua.com.kisit.unit11;
import ua.com.kisit.unit11.enity.*;
import ua.com.kisit.unit11.config.ConnectionToDb;
import ua.com.kisit.unit11.repository.CategoryRepository;
import ua.com.kisit.unit11.repository.ProductRepository;
import ua.com.kisit.unit11.repository.UserRepository;

import java.sql.Connection;
import java.util.List;

public class Main extends ConnectionToDb {
    Connection connection = null;


    public Main() {
        this.connection = getConnection("jdbc:mysql://localhost:3306/course-oop-2026-371","root","root1234");
    }

    static void main() {

        CategoryRepository categoryRepository= new CategoryRepository();
        List<Category> categories = categoryRepository.findAll();

        for (Category category : categories){
            System.out.println(category);
        }

        Category category = new Category();
        category.setName("Lego");
        category.setDescription("sdf dsf dsf ");
        category.setImage("/lego.jpg");

        // categoryRepository.save(category);

         Category category1 = categoryRepository.findById(2L);
        // System.out.println(category1);
        category1.setName("beer");
        category1.setImage("/beer.jpg");
        categoryRepository.update(category1);

        Category category2 = categoryRepository.findById(2L);
        System.out.println(category2);

//        categoryRepository.deleteById(2L);

       List<Category> categories1 =  categoryRepository.findAll();

       for(Category c : categories1){
           System.out.println(c);
       }

//       categoryRepository.deleteAll();
        List<Category> categories2 =  categoryRepository.findAll();

        for(Category c : categories2){
            System.out.println(c);
        }

      //  categoryRepository.save(category);


        ProductRepository productRepository = new ProductRepository();
        List<Product> products = productRepository.findAll();

        for(Product p: products){
            System.out.println(p);
        }


        Product product = productRepository.findById(2L);
        System.out.println("findById:" + product);


        Product product1 = new Product();
        product1.setName("Lego 8935");
        product1.setDescription("asd asd");
        product1.setImage("/1.jpg");
        product1.setPrice(1222.4);

        Category category3 = categoryRepository.findById(3L);
        product1.setCategory(category3);

//        productRepository.save(product1);

        List<Product> products1 = productRepository.findAll();

        for(Product p: products1){
            System.out.println(p);
        }


        UserRepository userRepository = new UserRepository();
        List<User> user = userRepository.findAll();

        System.out.println(user);


        User user1 =new User("2222","1234");
        userRepository.save(user1);


        List<User> users = userRepository.findAll();

        System.out.println(users);



    }

}
