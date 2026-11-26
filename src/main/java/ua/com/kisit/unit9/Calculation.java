package ua.com.kisit.unit9;

public abstract class Calculation {

    private String help =" Calculation";
    public String model = "T4";

    public double add(double x, double y){
        return x + y;
    }

    public abstract double sub(double x, double y);

    public abstract double mul(double x, double y);

    public abstract double div(double x, double y);


}
