package holdtheorbit.entities;

import java.util.HashSet;
import java.util.Set;

import holdtheorbit.util.Animation;

public class PiercingProjectile extends PlayerProjectile {

    private int piercesLeft;
    private final Set<Entity> alreadyHit;

    public PiercingProjectile(double x, double y, int width, int height,
                              Animation animation, int screenWidth, int pierces) {
        super(x, y, width, height, animation, screenWidth);
        this.piercesLeft = pierces;
        this.alreadyHit = new HashSet<>();
    }

    @Override
    public boolean canHit(Entity target) {
        return !alreadyHit.contains(target);
    }

    @Override
    public void onHitTarget(Entity target) {
        alreadyHit.add(target);
        piercesLeft--;
        if (piercesLeft <= 0) {
            onHit();
        }
    }
}
