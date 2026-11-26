package ua.com.kisit.lab4;

import java.math.BigDecimal;
import java.util.*;

public class Test {

    static void main() {

        Category category = new Category();
        category.setId(1L);
        category.setName("car");
        category.setDescription("casd asd sad");
        category.setImage("/car.jpg");

        Category category2 = new Category();
        category2.setId(2L);
        category2.setName("beer");
        category2.setDescription("asd casd asd sad");
        category2.setImage("/beer.jpg");

        Product car1 = new Product(1L, "as","as","q3wer",new BigDecimal(2000.44),category);
        Product car2 = new Product(2L, "seat","as asd","q3wer",new BigDecimal(5000.44),category);

        Product beer1 = new Product();
        beer1.setId(3L);
        beer1.setName("beer");
        beer1.setDescription("asdsa dsa d sa d");
        beer1.setPrice(new BigDecimal(234324234.32));
        beer1.setImage("/1.jpg");

        List<Product> products = new ArrayList<>();
        products.add(car1);
        products.add(car2);

        category.setProducts(products);

        System.out.println(category);
        System.out.println(car1);
        System.out.println(car2);

        for (Product p : products){
            System.out.println(p);
        }


        User user = new User(1L,"Pypkin","1234");
        Role roleUser= new Role(1L,"User");
        Role roleAdmin= new Role(2L,"Admin");

        HashSet<Role> roleSet = new HashSet<>();
        roleSet.add(roleAdmin);
        roleSet.add(roleUser);

        user.setRoleSet(roleSet);

        System.out.println(user);

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setFirstName("Vasya");
        customer.setLastName("Pyplin");
        customer.setPhone("51323");
        customer.setEmail("V1@ukr.net");

        customer.setUser(user);

        System.out.println(customer);

        Order order = new Order();
        order.setId(1L);
        order.setDateCreated(new Date());
        order.setCustomer(customer);

        ProductsHasOrders productsHasOrders = new ProductsHasOrders();
        productsHasOrders.setOrder(order);
        productsHasOrders.setProduct(car1);
        productsHasOrders.setQuantity((short) 1);
        productsHasOrders.setId(1L);

        ProductsHasOrders productsHasOrders2 = new ProductsHasOrders();
        productsHasOrders2.setOrder(order);
        productsHasOrders2.setProduct(beer1);
        productsHasOrders2.setQuantity((short) 20);
        productsHasOrders2.setId(2L);

        List<ProductsHasOrders> productsHasOrders1 = new ArrayList<>();
        productsHasOrders1.add(productsHasOrders);
        productsHasOrders1.add(productsHasOrders2);

        System.out.println(order);

        for(ProductsHasOrders p : productsHasOrders1){
            System.out.println(p);
        }
    }

}
