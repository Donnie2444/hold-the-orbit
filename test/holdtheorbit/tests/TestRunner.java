package holdtheorbit.tests;

import java.util.List;

public final class TestRunner {

    private TestRunner() {
    }

    public static void main(String[] args) {
        TestCase[] tests = {
            new ShieldTest(),
            new TriggerTest(),
            new RuleTest(),
            new RuleEngineTest(),
            new ScoreEntryTest(),
            new HighScoreStoreTest(),
            new DifficultyControllerTest(),
            new ResourceLoaderTest()
        };
        int failed = 0;
        int checks = 0;
        for (TestCase test : tests) {
            List<String> failures = test.execute();
            checks += test.getChecks();
            if (failures.isEmpty()) {
                System.out.println("PASS  " + test.getName() + " (" + test.getChecks() + " checks)");
            } else {
                failed++;
                System.out.println("FAIL  " + test.getName());
                for (String f : failures) {
                    System.out.println("      - " + f);
                }
            }
        }
        System.out.println();
        System.out.println(tests.length - failed + " of " + tests.length + " test groups passed, "
                           + checks + " checks in total.");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
