package ua.com.kisit.unit10.composite;

public class Car {

    private Long id = 1L;
    private String model = "T100";
    private String name ="sad";
    private int quantity = 2;
    private double sizeCar = 2340;

    private Engine engine;

    public Engine getEngine() {
        return new Engine(1L, "asd");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSizeCar() {
        return sizeCar;
    }

    public void setSizeCar(double sizeCar) {
        this.sizeCar = sizeCar;
    }

    public Car() {
        engine = new Engine();
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", model='" + model + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", sizeCar=" + sizeCar +
                ", engine=" + engine +
                '}';
    }
}
