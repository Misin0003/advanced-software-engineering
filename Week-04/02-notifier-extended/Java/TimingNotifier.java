import java.util.ArrayList;
import java.util.List;

public class TimingNotifier implements Notifier {
    private final Notifier next;
    public final List<Long> nanos = new ArrayList<>();
    public TimingNotifier(Notifier n) { next = n; }

    public void send(String to, String msg) {
        // TODO 5: mat edhe dështimin.
        long start = System.nanoTime();
        try {
            next.send(to, msg);
        } finally {
            nanos.add(System.nanoTime() - start);
        }
    }
}
