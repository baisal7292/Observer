package observercar;

public class FuelMonitor implements CarObserver {
    private final int alertThresholdPercent;

    public FuelMonitor(int alertThresholdPercent) {
        this.alertThresholdPercent = Math.max(0, Math.min(100, alertThresholdPercent));
    }

    @Override
    public void update(Car car, CarEvent event) {
        if (event.type() == EventType.FUEL_CHANGED) {
            int fuel = car.getFuelPercent();
            if (fuel <= alertThresholdPercent) {
                System.out.println("[FuelMonitor] ALERT: low fuel = " + fuel + "%");
            } else {
                System.out.println("[FuelMonitor] fuel ok = " + fuel + "%");
            }
        }
    }
}
