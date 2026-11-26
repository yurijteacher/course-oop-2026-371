package ua.com.kisit.lab4;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {

    private Long id;
    private Date dateCreated;
    private Customer customer;
    private Payment payment;
    private Delivery delivery;

    private List<ProductsHasOrders> productsHasOrdersList = new ArrayList<>();

    public List<ProductsHasOrders> getProductsHasOrdersList() {
        return productsHasOrdersList;
    }

    public void setProductsHasOrdersList(List<ProductsHasOrders> productsHasOrdersList) {
        this.productsHasOrdersList = productsHasOrdersList;
    }

    public Order() {
    }

    public Order(Long id, Date dateCreated, Payment payment, Delivery delivery) {
        this.id = id;
        this.dateCreated = dateCreated;
        this.payment = payment;
        this.delivery = delivery;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", dateCreated=" + dateCreated +
                ", customer=" + customer +
                ", payment=" + payment +
                ", delivery=" + delivery +
                ", productsHasOrdersList=" + productsHasOrdersList +
                '}';
    }
}
