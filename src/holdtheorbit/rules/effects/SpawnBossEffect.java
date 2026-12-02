package holdtheorbit.rules.effects;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.GameContext;

public class SpawnBossEffect implements Effect {

    @Override
    public void apply(GameContext context) {
        context.requestBoss();
    }

    @Override
    public String getName() {
        return "Spawn a boss immediately";
    }
}