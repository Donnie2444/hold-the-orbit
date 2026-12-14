package holdtheorbit.rules.options;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.EffectOption;
import holdtheorbit.rules.effects.FreezeEffect;

public class FreezeOption extends EffectOption {
    public FreezeOption() {
        super("Freeze all aliens (5 s)", false, 0, 0, 0);
    }
    @Override
    public Effect build(int value) {
        return new FreezeEffect();
    }
}