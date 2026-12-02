package holdtheorbit.rules.options;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.EffectOption;
import holdtheorbit.rules.effects.SpawnBossEffect;

public class SpawnBossOption extends EffectOption {
    public SpawnBossOption() {
        super("Spawn a boss", false, 0, 0, 0);
    }
    @Override
    public Effect build(int value) {
        return new SpawnBossEffect();
    }
}