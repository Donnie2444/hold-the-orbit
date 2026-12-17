package holdtheorbit.tests;

import holdtheorbit.rules.Effect;
import holdtheorbit.rules.GameContext;
import holdtheorbit.rules.GameState;
import holdtheorbit.rules.Rule;
import holdtheorbit.rules.triggers.LowHealthTrigger;

public class RuleTest extends TestCase {

    /** Test double: an Effect that only counts how often it was applied. */
    private static class CountingEffect implements Effect {
        private int applied;

        @Override
        public void apply(GameContext context) {
            applied++;
        }

        @Override
        public String getName() {
            return "Count";
        }
    }

    @Override
    public String getName() {
        return "A one-shot rule fires once and re-arms";
    }

    private static GameState health(int h) {
        return new GameState(0, h, 5, false, 0, 0, 1280);
    }

    @Override
    protected void run() {
        CountingEffect effect = new CountingEffect();
        Rule rule = new Rule(new LowHealthTrigger(2), effect, true);

        rule.evaluate(health(5), null);
        checkEquals(0, effect.applied, "nothing happens while the condition is false");
        rule.evaluate(health(2), null);
        checkEquals(1, effect.applied, "the effect runs when the condition becomes true");
        rule.evaluate(health(1), null);
        checkEquals(1, effect.applied, "a one-shot rule does not fire again while still true");
        rule.evaluate(health(4), null);
        rule.evaluate(health(2), null);
        checkEquals(2, effect.applied, "the rule re-arms after the condition was false");
    }
}
