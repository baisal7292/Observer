package observercar;

public class EngineControl implements CarObserver {
    private final double criticalTemp;

    public EngineControl(double criticalTemp) {
        this.criticalTemp = criticalTemp;
    }

    @Override
    public void update(Car car, CarEvent event) {
        if (event.type() == EventType.ENGINE_TEMP_CHANGED) {
            double t = car.getEngineTempCelsius();
            if (t >= criticalTemp) {
                System.out.println("[EngineControl] WARNING: engine overheating (" + t + "°C). Reducing power.");
                car.decelerate(20);
            } else {
                System.out.println("[EngineControl] engine temperature = " + t + "°C (normal)");
            }
        }
    }
}
