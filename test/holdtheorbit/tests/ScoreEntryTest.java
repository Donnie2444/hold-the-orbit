package holdtheorbit.tests;

import holdtheorbit.score.ScoreEntry;

public class ScoreEntryTest extends TestCase {

    @Override
    public String getName() {
        return "ScoreEntry converts to and from a line of text";
    }

    @Override
    protected void run() {
        ScoreEntry entry = new ScoreEntry("ADONAY", 1200, 7);
        checkEquals("ADONAY,1200,7", entry.toLine(), "toLine writes name, score and wave");

        ScoreEntry back = ScoreEntry.fromLine(entry.toLine());
        check(back != null, "a written line can be read back");
        checkEquals("ADONAY", back.getName(), "name survives the round trip");
        checkEquals(1200, back.getScore(), "score survives the round trip");
        checkEquals(7, back.getWave(), "wave survives the round trip");

        check(ScoreEntry.fromLine("broken line") == null, "a line without commas is ignored");
        check(ScoreEntry.fromLine("NAME,abc,3") == null, "a score that is not a number is ignored");
    }
}
