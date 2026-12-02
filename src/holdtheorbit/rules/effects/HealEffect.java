package holdtheorbit.rules.effects;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.GameContext;

public class HealEffect implements Effect {

    private final int amount;

    public HealEffect(int amount) {
        this.amount = amount;
    }

    @Override
    public void apply(GameContext context) {
        context.healPlayer(amount);
    }

    @Override
    public String getName() {
        return "Heal " + amount + " health";
    }
}