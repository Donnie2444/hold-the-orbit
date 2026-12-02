package holdtheorbit.rules.options;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.EffectOption;
import holdtheorbit.rules.effects.HealEffect;

public class HealOption extends EffectOption {
    public HealOption() {
        super("Heal health", true, 1, 5, 2);
    }
    @Override
    public Effect build(int value) {
        return new HealEffect(value);
    }
}