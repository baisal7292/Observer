package observercar;

public class Dashboard implements CarObserver {
    @Override
    public void update(Car car, CarEvent event) {
        System.out.println("[Dashboard] " + car.toString());
    }
}
