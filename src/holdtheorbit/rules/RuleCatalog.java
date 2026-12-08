package holdtheorbit.rules;

import java.util.ArrayList;
import java.util.List;

import holdtheorbit.rules.options.KillStreakOption;
import holdtheorbit.rules.options.LowHealthOption;
import holdtheorbit.rules.options.HalfwayCrossOption;
import holdtheorbit.rules.options.BossActiveOption;
import holdtheorbit.rules.options.ShieldOption;
import holdtheorbit.rules.options.HealOption;
import holdtheorbit.rules.options.FreezeOption;
import holdtheorbit.rules.options.ScreenWipeOption;
import holdtheorbit.rules.options.SpawnBossOption;

public class RuleCatalog {

    private final List<TriggerOption> triggers;
    private final List<EffectOption> effects;

    public RuleCatalog() {
        this.triggers = new ArrayList<>();
        this.effects = new ArrayList<>();
        registerTriggers();
        registerEffects();
    }

    private void registerTriggers() {
        triggers.add(new KillStreakOption());
        triggers.add(new LowHealthOption());
        triggers.add(new HalfwayCrossOption());
        triggers.add(new BossActiveOption());
    }

    private void registerEffects() {
        effects.add(new ShieldOption());
        effects.add(new HealOption());
        effects.add(new FreezeOption());
        effects.add(new ScreenWipeOption());
        effects.add(new SpawnBossOption());
    }

    public List<TriggerOption> getTriggers() {
        return triggers;
    }

    public List<EffectOption> getEffects() {
        return effects;
    }
}