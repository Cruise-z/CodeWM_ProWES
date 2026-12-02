
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        // Calls:
        //   - A01: Main.main(new String[]{}).
        //   - A02: new Main.Arena().
        //   - A13: arena.getWinnerId().
        //   - A10: arena.getTanks().
        // Expected:
        //   - No exception thrown by main.
        //   - getWinnerId() returns -1.
        //   - getTanks().size() returns 2.
        // Derivation: A01 constructs an Arena and returns; no global state persists. A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.

        // Call Main.main with no arguments
        Main.main(new String[]{});

        // Create a new Arena
        Main.Arena arena = new Main.Arena();

        // Verify winner ID is -1
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");

        // Verify there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");

        // Verify each tank is alive
        for (Main.Tank tank : tanks) {
            assertTrue(tank.isAlive(), "Each tank should be alive initially");
        }
    }

    @Test
    void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        // Calls:
        //   - A02: new Main.Arena().
        //   - A03: arena.reset().
        //   - A06: arena.turnRight(1) to face SOUTH.
        //   - A07: arena.moveForward(1) attempts to move into (1,2).
        //   - A11/A17/A18: arena.getTank(1).getX()/getY().
        // Expected:
        //   - getX() == 1, getY() == 1 (unchanged).
        // Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).

        // Create a new Arena and reset
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1
        Main.Tank tank1 = arena.getTank(1);

        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should now be facing SOUTH");

        // Move Tank 1 forward
        arena.moveForward(1);
        assertEquals(1, tank1.getX(), "Tank 1's X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's Y coordinate should remain 1");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        // Calls:
        //   - A02: new Main.Arena().
        //   - A03: arena.reset().
        //   - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //   - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        //   - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //   - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        // Expected:
        //   - After first hit: Tank 2 health == 1; projectiles size == 0.
        //   - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        // Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; collision removes the projectile and applies 1 damage (health: 2->1). Repeat sequence yields health: 1->0; Tank 2 destroyed; only Tank 1 remains alive, setting winnerId to 1.

        // Create a new Arena and reset
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1 and Tank 2
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        // Fire from Tank 1
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after firing");

        // Advance the game state three times
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1 and no projectiles remain
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health remaining");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after first tick");

        // Fire from Tank 1 again
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after second firing");

        // Advance the game state three times again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed, Tank 1 is the winner, and no projectiles remain
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after second tick");
    }
}