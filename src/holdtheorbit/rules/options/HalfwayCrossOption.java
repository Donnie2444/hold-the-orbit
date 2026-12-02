package holdtheorbit.rules.options;

import holdtheorbit.rules.Trigger;
import holdtheorbit.rules.TriggerOption;
import holdtheorbit.rules.triggers.HalfwayCrossTrigger;

public class HalfwayCrossOption extends TriggerOption {
    public HalfwayCrossOption() {
        super("Alien crosses halfway", false, 0, 0, 0);
    }
    @Override
    public Trigger build(int value) {
        return new HalfwayCrossTrigger();
    }
}