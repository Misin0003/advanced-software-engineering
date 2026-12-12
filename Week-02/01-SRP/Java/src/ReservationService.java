
public class ReservationService {

    private final Course course;
    private final Price price;
    private final MemoryStore store;
    private final SMS sms;

    public ReservationService(
            Course course,
            Price price,
            MemoryStore store,
            SMS sms) {

        this.course = course;
        this.price = price;
        this.store = store;
        this.sms = sms;
    }

    public String reserve(Student student) {

        if (course.seats <= 0) {
            return "FULL";
        }

        int total = price.calculate(student, course);

        Reservation reservation = new Reservation(
            student.name,
            course.title,
            total
        );

        store.save(reservation);

        course.seats--;

        sms.send(student, course, total);

        return "CONFIRMED";
    }
}
