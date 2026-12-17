package holdtheorbit.tests;

import holdtheorbit.waves.DifficultyController;

public class DifficultyControllerTest extends TestCase {

    @Override
    public String getName() {
        return "DifficultyController adapts and stays between 1 and 12";
    }

    @Override
    protected void run() {
        DifficultyController easy = new DifficultyController();
        double start = easy.getLevel();
        easy.recordWaveResult(300, 1.0);
        check(easy.getLevel() > start, "a fast wave with full health raises the level");

        DifficultyController hard = new DifficultyController();
        hard.recordWaveResult(2000, 0.2);
        checkEquals(1.0, hard.getLevel(), "the level never drops below 1");

        DifficultyController max = new DifficultyController();
        for (int i = 0; i < 50; i++) {
            max.recordWaveResult(100, 1.0);
        }
        checkEquals(12.0, max.getLevel(), "the level never goes above 12");
    }
}
