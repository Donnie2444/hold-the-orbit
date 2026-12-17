package holdtheorbit.tests;

import holdtheorbit.rules.GameState;
import holdtheorbit.rules.Trigger;
import holdtheorbit.rules.triggers.KillStreakTrigger;
import holdtheorbit.rules.triggers.LowHealthTrigger;

public class TriggerTest extends TestCase {

    @Override
    public String getName() {
        return "Triggers read only the GameState snapshot";
    }

    private static GameState state(int killStreak, int health) {
        return new GameState(killStreak, health, 5, false, 0, 0, 1280);
    }

    @Override
    protected void run() {
        Trigger streak = new KillStreakTrigger(5);
        check(!streak.isMet(state(4, 5)), "kill streak 4 does not meet a target of 5");
        check(streak.isMet(state(5, 5)), "kill streak 5 meets a target of 5");
        checkEquals(5, streak.streakTarget(), "KillStreakTrigger reports its target");

        Trigger lowHealth = new LowHealthTrigger(2);
        check(!lowHealth.isMet(state(0, 3)), "health 3 is not low for a threshold of 2");
        check(lowHealth.isMet(state(0, 2)), "health 2 is low for a threshold of 2");
        checkEquals(-1, lowHealth.streakTarget(), "other triggers keep the default streakTarget");
    }
}
