
public class Price {

    public int calculate(Student student, Course course) {

        int fee = course.fee;

        if ("STUDENT".equals(student.plan)) {
            return (int) (fee * 90L / 100);
        }

        return fee;
    }
}
