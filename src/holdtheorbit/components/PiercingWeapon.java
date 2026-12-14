package holdtheorbit.components;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import holdtheorbit.entities.PiercingProjectile;
import holdtheorbit.entities.PlayerProjectile;
import holdtheorbit.util.Animation;
import holdtheorbit.util.ImageEffects;

public class PiercingWeapon extends Weapon {

    private static final int PIERCES = 3;
    private static final Color LASER_COLOR = new Color(255, 90, 220);

    public PiercingWeapon(Weapon base) {
        super(base.getScreenWidth(), ImageEffects.tint(base.getBoltFrames(), LASER_COLOR));
    }

    @Override
    public PlayerProjectile fire(double x, double y) {
        Animation anim = new Animation(getBoltFrames(), 12);
        return new PiercingProjectile(x, y, 56, 18, anim, getScreenWidth(), PIERCES);
    }

    @Override
    public List<PlayerProjectile> fire(int spreadCount, double x, double y) {
        List<PlayerProjectile> shots = new ArrayList<>();
        shots.add(fire(x, y));
        return shots;
    }
}
