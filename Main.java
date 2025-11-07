package observercar;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Car car = new Car(60, 85.0, 80);

        FuelMonitor fuelMonitor = new FuelMonitor(15);
        EngineControl engineControl = new EngineControl(105.0);
        Dashboard dashboard = new Dashboard();

        car.attach(fuelMonitor);
        car.attach(engineControl);
        car.attach(dashboard);

        System.out.println("--- Starting simulation ---");

        car.accelerate(10);
        Thread.sleep(150);

        car.consumeFuel(10);
        Thread.sleep(150);

        car.setEngineTempCelsius(98.5);
        Thread.sleep(150);

        car.consumeFuel(40);
        Thread.sleep(150);

        car.setEngineTempCelsius(109.0);
        Thread.sleep(150);

        System.out.println("--- Simulation finished ---");
    }
}
