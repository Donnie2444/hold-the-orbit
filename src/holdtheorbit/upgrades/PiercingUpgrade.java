package holdtheorbit.upgrades;

import holdtheorbit.components.PiercingWeapon;
import holdtheorbit.entities.Spaceship;

public class PiercingUpgrade extends Upgrade {

    public PiercingUpgrade() {
        super(600);
    }

    @Override
    public void apply(UpgradeContext ctx) {
        Spaceship player = ctx.getPlayer();
        player.equipWeapon(new PiercingWeapon(player.getWeapon()));
    }

    @Override
    public void expire(UpgradeContext ctx) {
        ctx.getPlayer().resetWeapon();
    }

    @Override
    public String getLabel() {
        return "PIERCING LASER";
    }
}
