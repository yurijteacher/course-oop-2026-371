package ua.com.kisit.unit9.calculcation;

public class Test {
    static void main() {

        Calc calculation = new Calc();

        calculation.print();
        System.out.println(calculation.sub(1,1));
        System.out.println(calculation.mul(2,1));
        System.out.println(calculation.div(3,1));

        System.out.println(Calculation.add(1, 1));

        System.out.println(Calculation.a);

    }
}
