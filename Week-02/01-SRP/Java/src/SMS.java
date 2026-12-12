import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SMS {

    private final List<String> messages = new ArrayList<>();

    public String send(Student student, Course course, int total) {
        String price = String.format(
            Locale.ROOT,
            "%d,%02d €",
            total / 100,
            total % 100
        );

        String message = student.name + ", "
                + course.title
                + " u konfirmua për "
                + price;
        messages.add(message);
        return message;
    }

    public List<String> getMessages() {
        return messages;
    }
}
