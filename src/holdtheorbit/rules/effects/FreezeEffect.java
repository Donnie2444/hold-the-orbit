package holdtheorbit.rules.effects;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.GameContext;

public class FreezeEffect implements Effect {

    @Override
    public void apply(GameContext context) {
        context.freezeAllAliens();
    }

    @Override
    public String getName() {
        return "Freeze all aliens (5 s)";
    }
}