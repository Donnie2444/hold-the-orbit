package holdtheorbit.rules.triggers;

import holdtheorbit.rules.GameState;
import holdtheorbit.rules.Trigger;

public class LowHealthTrigger implements Trigger {

    private final int threshold;

    public LowHealthTrigger(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean isMet(GameState state) {
        return state.getPlayerHealth() <= threshold;
    }

    @Override
    public String getName() {
        return "Health drops to " + threshold;
    }
}