package holdtheorbit.combat;

import holdtheorbit.entities.Alien;
import holdtheorbit.entities.PlayerProjectile;
import holdtheorbit.util.EntityManager;

public final class CollisionManager {

    private CollisionManager() { }

    public static int resolve(EntityManager<PlayerProjectile> projectiles,
                              EntityManager<Alien> aliens) {
        int destroyed = 0;

        for (PlayerProjectile bolt : projectiles.getEntities()) {
            if (!bolt.isAlive()) {
                continue;
            }
            for (Alien alien : aliens.getEntities()) {
                if (!alien.isAlive()) {
                    continue;
                }
                if (bolt.canHit(alien)
                        && bolt.getBounds().intersects(alien.getBounds())) {
                    alien.takeHit(bolt.getDamage());
                    bolt.onHitTarget(alien);
                    if (alien.isDestroyed()) {
                        destroyed++;
                    }
                    if (!bolt.isAlive()) {
                        break;
                    }
                }
            }
        }
        return destroyed;
    }
}