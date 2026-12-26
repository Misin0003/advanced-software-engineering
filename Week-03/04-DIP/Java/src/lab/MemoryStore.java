package lab;

import java.util.*;

class MemoryStore implements Generalstorage {
    final List<Reservation> rows = new ArrayList<>();

    @Override
    public void save(Reservation r) {
        rows.add(r);
    }

    @Override
    public int count() { return rows.size(); }
}
