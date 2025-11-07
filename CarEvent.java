package observercar;

import java.util.Objects;

public record CarEvent(EventType type) {
    public CarEvent(EventType type) {
        this.type = Objects.requireNonNull(type);
    }
}
