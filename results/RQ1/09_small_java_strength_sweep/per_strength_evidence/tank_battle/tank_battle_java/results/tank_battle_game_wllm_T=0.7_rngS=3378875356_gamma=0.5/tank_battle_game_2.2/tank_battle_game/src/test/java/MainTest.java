
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Test method: testMainEntry
        // 1. Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        // 2. Calls:
        //   - A01: Main.main(new String[]{}).
        //   - A02: new Main.Arena().
        //   - A13: arena.getWinnerId().
        //   - A10: arena.getTanks().
        // 3. Expected:
        //   - No exception thrown by main.
        //   - getWinnerId() returns -1.
        //   - getTanks().size() returns 2.
        // 4. Derivation: A01 constructs an Arena and returns; no global state persists. A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.

        // Call the main method (though it doesn't affect our test state)
        Main.main(new String[]{});

        // Construct a new Arena to test its initial state
        Main.Arena arena = new Main.Arena();

        // Verify the winner is not set initially
        assertEquals(-1, arena.getWinnerId());

        // Verify there are two tanks in the arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify each tank's initial state
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1);
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(2, tank1.getHealth());
        assertTrue(tank1.isAlive());

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(2, tank2.getHealth());
        assertTrue(tank2.isAlive());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Test method: testMovementObstacleBlocking
        // 1. Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        // 2. Calls:
        //   - A02: new Main.Arena().
        //   - A03: arena.reset().
        //   - A06: arena.turnRight(1) to face SOUTH.
        //   - A07: arena.moveForward(1) attempts to move into (1,2).
        //   - A11/A17/A18: arena.getTank(1).getX()/getY().
        // 3. Expected:
        //   - getX() == 1, getY() == 1 (unchanged).
        // 4. Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).

        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1's position has not changed
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // Test method: testProjectileHitAndWinner
        // 1. Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        // 2. Calls:
        //   - A02: new Main.Arena().
        //   - A03: arena.reset().
        //   - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //   - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        //   - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //   - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        // 3. Expected:
        //   - After first hit: Tank 2 health == 1; projectiles size == 0.
        //   - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        // 4. Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; collision removes the projectile and applies 1 damage (health: 2->1). Repeat sequence yields health: 1->0; Tank 2 destroyed; only Tank 1 remains alive, setting winnerId to 1.

        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);

        // Advance the projectile three times to hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1 and projectile is removed
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);

        // Advance the projectile three times to hit Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed and projectile is removed
        assertFalse(tank2.isAlive());
        assertEquals(0, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Verify Tank 1 is the winner
        assertEquals(1, arena.getWinnerId());
    }
}