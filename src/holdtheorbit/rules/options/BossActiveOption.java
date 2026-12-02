package holdtheorbit.rules.options;

import holdtheorbit.rules.Trigger;
import holdtheorbit.rules.TriggerOption;
import holdtheorbit.rules.triggers.BossActiveTrigger;

public class BossActiveOption extends TriggerOption {
    public BossActiveOption() {
        super("A boss is on screen", false, 0, 0, 0);
    }
    @Override
    public Trigger build(int value) {
        return new BossActiveTrigger();
    }
}