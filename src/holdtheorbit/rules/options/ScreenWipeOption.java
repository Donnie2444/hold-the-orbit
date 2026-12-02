package holdtheorbit.rules.options;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.EffectOption;
import holdtheorbit.rules.effects.ScreenWipeEffect;

public class ScreenWipeOption extends EffectOption {
    public ScreenWipeOption() {
        super("Wipe all aliens", false, 0, 0, 0);
    }
    @Override
    public Effect build(int value) {
        return new ScreenWipeEffect();
    }
}