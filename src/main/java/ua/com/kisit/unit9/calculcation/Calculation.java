package ua.com.kisit.unit9.calculcation;

public interface Calculation {

    final double a = 5;

    static double add(double x, double y){
     return x + y;
    }

    default double sub(double x, double y){
        return x-y;
    }

    double mul(double x, double y);
    double div(double x, double y);

}
