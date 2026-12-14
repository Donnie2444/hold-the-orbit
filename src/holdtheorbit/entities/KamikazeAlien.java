package holdtheorbit.entities;

import holdtheorbit.util.Animation;

public class KamikazeAlien extends Alien {

    private static final double TURN_SPEED = 1.6;
    private static final double DIVE_DISTANCE = 450;
    private static final double DIVE_BOOST = 1.9;

    private final Animation animation;
    private final Entity target;

    public KamikazeAlien(double x, double y, int width, int height,
                         Animation animation, double speed, int earthLine,
                         int screenRight, Entity target) {
        super(x, y, width, height, 1, speed, earthLine, screenRight);
        this.animation = animation;
        this.target = target;
    }

    @Override
    public void moveStep() {
        if (isFrozen()) {
            super.moveStep();
            return;
        }
        double myCenter = getY() + getHeight() / 2.0;
        double targetCenter = target.getY() + target.getHeight() / 2.0;
        double dy = targetCenter - myCenter;
        if (dy > TURN_SPEED)       { dy = TURN_SPEED; }
        else if (dy < -TURN_SPEED) { dy = -TURN_SPEED; }

        boolean diving = getX() - (target.getX() + target.getWidth()) < DIVE_DISTANCE;
        double dx = diving ? getSpeedValue() * DIVE_BOOST : getSpeedValue();
        move(-dx, dy);
    }

    @Override
    protected Animation activeAnimation() {
        return animation;
    }
}
