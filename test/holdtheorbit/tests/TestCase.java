package holdtheorbit.tests;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class of every test group. A subclass writes its checks in run();
 * the runner collects the failures. No external test library is needed.
 */
public abstract class TestCase {

    private final List<String> failures = new ArrayList<>();
    private int checks;

    public abstract String getName();

    protected abstract void run() throws Exception;

    public final List<String> execute() {
        failures.clear();
        checks = 0;
        try {
            run();
        } catch (Exception e) {
            failures.add("unexpected " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        return failures;
    }

    public int getChecks() {
        return checks;
    }

    protected void check(boolean condition, String description) {
        checks++;
        if (!condition) {
            failures.add(description);
        }
    }

    protected void checkEquals(Object expected, Object actual, String description) {
        check(expected == null ? actual == null : expected.equals(actual),
              description + " (expected " + expected + ", got " + actual + ")");
    }
}
