package holdtheorbit.rules.triggers;

import holdtheorbit.rules.GameState;
import holdtheorbit.rules.Trigger;

public class KillStreakTrigger implements Trigger {

    private final int target;

    public KillStreakTrigger(int target) {
        this.target = target;
    }

    public int getTarget() {
        return target;
    }

    @Override
    public int streakTarget() {
        return target;
    }

    @Override
    public boolean isMet(GameState state) {
        return state.getKillStreak() >= target;
    }

    @Override
    public String getName() {
        return "Kill streak of " + target;
    }
}