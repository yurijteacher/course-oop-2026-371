package ua.com.kisit.unit10.agregation;

public class Car {

    private Long id;

    private String model;
    private double sizeCar;

    private Engine engine;

    public Car() {
    }

    public Car(Long id, String model, double sizeCar, Engine engine) {
        this.id = id;
        this.model = model;
        this.sizeCar = sizeCar;
        this.engine = engine;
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

    public double getSizeCar() {
        return sizeCar;
    }

    public void setSizeCar(double sizeCar) {
        this.sizeCar = sizeCar;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", model='" + model + '\'' +
                ", sizeCar=" + sizeCar +
                ", engine=" + engine +
                '}';
    }
}
