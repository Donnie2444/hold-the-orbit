package holdtheorbit.tests;

import holdtheorbit.components.Shield;

public class ShieldTest extends TestCase {

    @Override
    public String getName() {
        return "Shield absorbs a fixed number of hits";
    }

    @Override
    protected void run() {
        Shield shield = new Shield(2);
        check(shield.isActive(), "a new shield with 2 hits is active");
        check(shield.absorbHit(), "first hit is absorbed");
        check(shield.absorbHit(), "second hit is absorbed");
        check(!shield.isActive(), "shield is used up after 2 hits");
        check(!shield.absorbHit(), "a used-up shield absorbs nothing");
        checkEquals(0, shield.getHitsRemaining(), "hits remaining never goes below zero");
    }
}
