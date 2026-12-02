package holdtheorbit.rules.options;

import holdtheorbit.rules.Trigger;
import holdtheorbit.rules.TriggerOption;
import holdtheorbit.rules.triggers.KillStreakTrigger;

public class KillStreakOption extends TriggerOption {
    public KillStreakOption() {
        super("Kill streak of", true, 3, 20, 8);
    }
    @Override
    public Trigger build(int value) {
        return new KillStreakTrigger(value);
    }
}