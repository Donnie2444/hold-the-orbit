package holdtheorbit.tests;

import holdtheorbit.exceptions.InvalidRuleException;
import holdtheorbit.rules.Rule;
import holdtheorbit.rules.RuleEngine;
import holdtheorbit.rules.effects.HealEffect;
import holdtheorbit.rules.effects.ShieldEffect;
import holdtheorbit.rules.triggers.KillStreakTrigger;
import holdtheorbit.rules.triggers.LowHealthTrigger;

public class RuleEngineTest extends TestCase {

    @Override
    public String getName() {
        return "RuleEngine refuses duplicate rules";
    }

    @Override
    protected void run() throws Exception {
        RuleEngine engine = new RuleEngine();
        checkEquals(-1, engine.getStreakThreshold(), "no kill-streak rule gives -1");

        engine.addRule(new Rule(new LowHealthTrigger(2), new HealEffect(3), true));
        engine.addRule(new Rule(new KillStreakTrigger(5), new ShieldEffect(2), true));
        checkEquals(2, engine.getRuleCount(), "two different rules are accepted");
        checkEquals(5, engine.getStreakThreshold(), "the engine finds the kill-streak target");

        boolean refused = false;
        try {
            engine.addRule(new Rule(new LowHealthTrigger(1), new HealEffect(1), true));
        } catch (InvalidRuleException e) {
            refused = true;
        }
        check(refused, "the same trigger and effect pair throws InvalidRuleException");
        checkEquals(2, engine.getRuleCount(), "the refused rule is not added");
    }
}
