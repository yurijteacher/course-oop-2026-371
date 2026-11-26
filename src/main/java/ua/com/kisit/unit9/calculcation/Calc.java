package ua.com.kisit.unit9.calculcation;

public class Calc implements Calculation, Information{

    @Override
    public double mul(double x, double y) {
        return x * y;
    }

    @Override
    public double div(double x, double y) {

//        if(y!=0){
//            return x/y;
//        } else {
//            return 0;
//        }


        return (y!=0) ? x/y : 0;
    }

    @Override
    public void print() {
        System.out.println("Calculation ...");
    }
}
