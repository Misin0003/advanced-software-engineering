import java.util.HashMap;
import java.util.Map;

@FunctionalInterface
interface Policy {
    int price(int fee);
}

public class Price {
    private final Map<String, Policy> policies = new HashMap<>();

    public Price() {
        register("STUDENT", fee -> fee * 90 / 100);
        register("STANDARD", fee -> fee);
    }

    public void register(String plan, Policy policy) {
        policies.put(plan, policy);
    }

    public int calculate(Student student, Course course) {
        Policy policy = policies.get(student.plan);
        if (policy == null) {
            policy = fee -> fee;
        }
        return policy.price(course.fee);
    }
}
