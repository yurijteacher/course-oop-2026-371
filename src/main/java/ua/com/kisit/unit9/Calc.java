package ua.com.kisit.unit9;

public class Calc extends Calculation{

    @Override
    public double sub(double x, double y) {
        return x-y;
    }

    @Override
    public double mul(double x, double y) {
        return x * y;
    }

    @Override
    public double div(double x, double y) {
        return (y!=0) ? x/y : 0;
    }
}
