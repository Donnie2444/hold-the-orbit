package holdtheorbit.rules;

import holdtheorbit.components.Shield;
import holdtheorbit.entities.Alien;
import holdtheorbit.entities.Spaceship;
import holdtheorbit.util.EntityManager;

public class GameContext {

    private final Spaceship player;
    private final EntityManager<Alien> aliens;
    private boolean bossRequested;
    private int freezeFramesLeft;
    private static final int RULE_FREEZE_FRAMES = 300;

    public GameContext(Spaceship player, EntityManager<Alien> aliens) {
        this.player = player;
        this.aliens = aliens;
        this.bossRequested = false;
    }

    public void freezeAllAliens() {
        freezeFramesLeft = RULE_FREEZE_FRAMES;
        for (Alien a : aliens.getEntities()) {
            a.setFrozen(true);
        }
    }

    public void tick() {
        if (freezeFramesLeft <= 0) {
            return;
        }
        freezeFramesLeft--;
        boolean stillFrozen = freezeFramesLeft > 0;
        for (Alien a : aliens.getEntities()) {
            a.setFrozen(stillFrozen);
        }
    }

    public void healPlayer(int amount) {
        player.heal(amount);
    }

    public void grantShield(int hits) {
        player.attachShield(new Shield(hits));
    }

    public void unfreezeAllAliens() {
        for (Alien a : aliens.getEntities()) {
            a.setFrozen(false);
        }
    }

    public void wipeAllAliens() {
        for (Alien a : aliens.getEntities()) {
            a.takeHit(9999);
        }
    }

    public void requestBoss() {
        bossRequested = true;
    }

    public boolean isBossRequested() {
        return bossRequested;
    }

    public void clearBossRequest() {
        bossRequested = false;
    }
}