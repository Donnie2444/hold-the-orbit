package holdtheorbit.entities;

import holdtheorbit.interfaces.Destructible;

public class Earth implements Destructible {

    private final int maxHealth;
    private int health;

    public Earth(int maxHealth) {
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    @Override
    public void takeHit(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }

    @Override
    public boolean isDestroyed() {
        return health <= 0;
    }

    public int getHealth()    { return health; }
    public int getMaxHealth() { return maxHealth; }
}
