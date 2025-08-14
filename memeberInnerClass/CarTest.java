package memeberInnerClass;

public class CarTest {
    public static void main(String[] args) {
        Car car = new Car("Tata Nano");
        Car.Engine engine = car.new Engine();

        Car car2 = new Car("Hyundai Creta");
        Car.Engine engine2 = car2.new Engine();

        engine.start();
        engine.start();
        engine.stop();
        engine2.start();
        engine.stop();
        engine2.start();
        engine2.stop();
        engine.start();
    }
}
