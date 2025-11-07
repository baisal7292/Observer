package observercar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Car {
    private final List<CarObserver> observers = Collections.synchronizedList(new ArrayList<>());

    private int fuelPercent;
    private double engineTempCelsius;
    private int speedKph;

    public Car(int initialFuel, double initialEngineTemp, int initialSpeed) {
        setFuelPercent(initialFuel);
        setEngineTempCelsius(initialEngineTemp);
        setSpeedKph(initialSpeed);
    }

    public void attach(CarObserver observer) {
        Objects.requireNonNull(observer, "observer must not be null");
        if (!observers.contains(observer)) observers.add(observer);
    }

    private void notifyObservers(CarEvent event) {
        List<CarObserver> snapshot;
        synchronized (observers) {
            snapshot = new ArrayList<>(observers);
        }
        for (CarObserver o : snapshot) {
            try {
                o.update(this, event);
            } catch (RuntimeException ex) {
                System.err.println("Observer threw exception: " + ex.getMessage());
            }
        }
    }

    public void setFuelPercent(int fuelPercent) {
        int normalized = Math.max(0, Math.min(100, fuelPercent));
        if (this.fuelPercent != normalized) {
            this.fuelPercent = normalized;
            notifyObservers(new CarEvent(EventType.FUEL_CHANGED));
        }
    }

    public void setEngineTempCelsius(double engineTempCelsius) {
        if (Double.compare(this.engineTempCelsius, engineTempCelsius) != 0) {
            this.engineTempCelsius = engineTempCelsius;
            notifyObservers(new CarEvent(EventType.ENGINE_TEMP_CHANGED));
        }
    }

    public void setSpeedKph(int speedKph) {
        int normalized = Math.max(0, speedKph);
        if (this.speedKph != normalized) {
            this.speedKph = normalized;
            notifyObservers(new CarEvent(EventType.SPEED_CHANGED));
        }
    }

    public void accelerate(int deltaKph) {
        setSpeedKph(this.speedKph + deltaKph);
    }

    public void decelerate(int deltaKph) {
        setSpeedKph(Math.max(0, this.speedKph - deltaKph));
    }

    public void consumeFuel(int percent) {
        setFuelPercent(this.fuelPercent - percent);
    }

    public int getFuelPercent() { return fuelPercent; }
    public double getEngineTempCelsius() { return engineTempCelsius; }

    @Override
    public String toString() {
        return String.format("Car[fuel=%d%%, engine=%.1f°C, speed=%dkph]", fuelPercent, engineTempCelsius, speedKph);
    }
}
