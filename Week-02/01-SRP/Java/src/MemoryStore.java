import java.util.ArrayList;
import java.util.List;

public class MemoryStore {

    private final List<Reservation> reservations = new ArrayList<>();
    private final List<Integer> charges = new ArrayList<>();

    public void save(Reservation reservation) {
        reservations.add(reservation);
        charges.add(reservation.cents);
    }

    public List<Reservation> getAll() {
        return reservations;
    }

    public List<Integer> getCharges() {
        return charges;
    }
}
