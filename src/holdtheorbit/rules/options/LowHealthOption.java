package holdtheorbit.rules.options;

import holdtheorbit.rules.Trigger;
import holdtheorbit.rules.TriggerOption;
import holdtheorbit.rules.triggers.LowHealthTrigger;

public class LowHealthOption extends TriggerOption {
    public LowHealthOption() {
        super("Health drops to", true, 1, 4, 2);
    }
    @Override
    public Trigger build(int value) {
        return new LowHealthTrigger(value);
    }
}
