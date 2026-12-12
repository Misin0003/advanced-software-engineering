import java.util.List;

public class ReservationTest {

    static void check(boolean ok, String field) {
        if (!ok) {
            throw new AssertionError(field);
        }
    }

    public static void main(String[] args) {
        Course course = new Course("Java Advanced", 10000, 1);
        Price price = new Price();
        MemoryStore store = new MemoryStore();
        SMS sms = new SMS();
        ReservationService service = new ReservationService(course, price, store, sms);

        check(service.reserve(new Student("Ana", "STUDENT")).equals("CONFIRMED"), "Ana");
        check(course.seats == 0, "Kapaciteti");
        check(service.reserve(new Student("Ben", "STANDARD")).equals("FULL"), "Ben");
        check(course.seats == 0 && store.getAll().size() == 1, "Rezervimet");

        Reservation reservation = store.getAll().get(0);
        check(reservation.student.equals("Ana")
                && reservation.course.equals("Java Advanced")
                && reservation.cents == 9000, "Rezervimi");
        check(store.getCharges().equals(List.of(9000)), "Pagesat");
        check(sms.getMessages().equals(List.of(
                "Ana, Java Advanced u konfirmua për 90,00 €")), "SMS");

        System.out.println("OK");
    }
}
