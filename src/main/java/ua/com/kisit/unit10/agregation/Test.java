package ua.com.kisit.unit10.agregation;

public class Test {

    static void main() {
        Engine engine = new Engine();
        engine.setId(1L);
        engine.setName("S500");
        engine.setQuantity(4);

        Engine engine2 = new Engine();
        engine.setId(2L);
        engine.setName("S600");
        engine.setQuantity(4);

        Car car = new Car(1L, "TT", 2500, engine);

        Engine engine3 = engine;
        car.setEngine(engine2);

    }
}
