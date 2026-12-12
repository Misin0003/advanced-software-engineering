public class Main {

    public static void main(String[] args) {
        Course course = new Course("Java Advanced", 10000, 1);
        Price price = new Price();
        MemoryStore store = new MemoryStore();
        SMS sms = new SMS();
        ReservationService service = new ReservationService(course, price, store, sms);

        System.out.println("Ana: " + service.reserve(new Student("Ana", "STUDENT")));
        System.out.println("Ben: " + service.reserve(new Student("Ben", "STANDARD")));
        System.out.println("Mesazhi: " + sms.getMessages().get(0));
        System.out.println("Pagesat në centë: " + store.getCharges());
        System.out.println("Vende të lira: " + course.seats);
    }
}
