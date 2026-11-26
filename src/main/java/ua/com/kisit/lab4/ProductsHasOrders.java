package ua.com.kisit.lab4;

public class ProductsHasOrders {

    private Long id;
    private Product product;
    private Order order;
    private short quantity;

    public ProductsHasOrders() {
    }

    public ProductsHasOrders(Product product, Order order, short quantity) {
        this.product = product;
        this.order = order;
        this.quantity = quantity;
    }

    public ProductsHasOrders(Long id, Product product, Order order, short quantity) {
        this.id = id;
        this.product = product;
        this.order = order;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public short getQuantity() {
        return quantity;
    }

    public void setQuantity(short quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ProductsHasOrders{" +
                "id=" + id +
                ", product=" + product +
                ", order=" + order +
                ", quantity=" + quantity +
                '}';
    }
}
