package holdtheorbit.tests;

import java.io.File;
import java.util.List;

import holdtheorbit.score.HighScoreStore;
import holdtheorbit.score.ScoreEntry;

public class HighScoreStoreTest extends TestCase {

    @Override
    public String getName() {
        return "HighScoreStore keeps the top 5 and saves them to the file";
    }

    @Override
    protected void run() throws Exception {
        File file = File.createTempFile("highscores", ".txt");
        file.deleteOnExit();
        HighScoreStore store = new HighScoreStore(file.getPath());
        check(store.qualifies(1), "any score qualifies while the list has free places");

        int[] scores = {300, 900, 100, 700, 500, 800, 200};
        for (int i = 0; i < scores.length; i++) {
            store.addScore(new ScoreEntry("P" + i, scores[i], i + 1));
        }
        List<ScoreEntry> top = store.getEntries();
        checkEquals(5, top.size(), "only five entries are kept");
        checkEquals(900, top.get(0).getScore(), "the best score is first");
        checkEquals(300, top.get(4).getScore(), "the fifth best score is last");
        check(!store.qualifies(250), "a score below the fifth place does not qualify");
        check(store.qualifies(350), "a score above the fifth place qualifies");

        HighScoreStore reloaded = new HighScoreStore(file.getPath());
        checkEquals(5, reloaded.getEntries().size(), "the saved file is read back");
        checkEquals("P1", reloaded.getEntries().get(0).getName(), "the order is kept after reloading");
    }
}
