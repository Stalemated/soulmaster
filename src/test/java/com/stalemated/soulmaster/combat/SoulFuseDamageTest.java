package com.stalemated.soulmaster.combat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SoulFuseDamageTest {
    @Test
    void soulFuseAboveItsBaseDealsThatShareOfSoulPower() {
        assertEquals(10.0f, SoulFuseDamage.bonusDamage(125.0, 40.0));
    }

    @Test
    void aBonusTooSmallStillDealsTheMinimum() {
        assertEquals(0.1f, SoulFuseDamage.bonusDamage(101.0, 2.0));
    }

    @Test
    void soulFuseAtItsBaseDealsNothing() {
        assertEquals(0.0f, SoulFuseDamage.bonusDamage(100.0, 40.0));
    }
}
