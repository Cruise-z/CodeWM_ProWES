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
        //    - A01: Main.main(new String[]{}).
        //    - A02: new Main.Arena().
        //    - A13: arena.getWinnerId().
        //    - A10: arena.getTanks().
        // 3. Expected:
        //    - No exception thrown by main.
        //    - getWinnerId() returns -1.
        //    - getTanks().size() returns 2.
        // 4. Derivation: A01 constructs an Arena and returns; no global state persists. A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.

        // Call the main method to ensure it doesn't throw any exceptions
        Main.main(new String[]{});

        // Construct a new Arena
        Main.Arena arena = new Main.Arena();

        // Check the winner id
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");

        // Check the number of tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Test method: testMovementObstacleBlocking
        // 1. Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        // 2. Calls:
        //    - A02: new Main.Arena().
        //    - A03: arena.reset().
        //    - A06: arena.turnRight(1) to face SOUTH.
        //    - A07: arena.moveForward(1) attempts to move into (1,2).
        //    - A11/A17/A18: arena.getTank(1).getX()/getY().
        // 3. Expected:
        //    - getX() == 1, getY() == 1 (unchanged).
        // 4. Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).

        // Construct a new Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should block due to the obstacle at (1,2)
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's X-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's Y-coordinate should remain 1");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Test method: testProjectileHitAndWinner
        // 1. Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        // 2. Calls:
        //    - A02: new Main.Arena().
        //    - A03: arena.reset().
        //    - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        //    - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        // 3. Expected:
        //    - After first hit: Tank 2 health == 1; projectiles size == 0.
        //    - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        // 4. Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; collision removes the projectile and applies 1 damage (health: 2->1). Repeat sequence yields health: 1->0; Tank 2 destroyed; only Tank 1 remains alive, setting winnerId to 1.

        // Construct a new Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires a projectile at Tank 2
        arena.fire(1);

        // Advance the projectile three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's health after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");

        // Check the number of remaining projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the first hit");

        // Second attack: Tank 1 fires another projectile at Tank 2
        arena.fire(1);

        // Advance the projectile three times again
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's health and alive status after the second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");

        // Check the number of remaining projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the second hit");

        // Check the winner ID
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");
    }
}