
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
        List<Main.Arena.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");

        // Verify tanks are correctly initialized
        Main.Arena.Tank tank1 = tanks.get(0);
        Main.Arena.Tank tank2 = tanks.get(1);
        assertTrue((tank1.getId() == 1 && tank1.getX() == 1 && tank1.getY() == 1 && tank1.getDirection() == Main.Arena.Direction.EAST && tank1.getHealth() == 2 && tank1.isAlive()) ||
                   (tank1.getId() == 2 && tank1.getX() == 5 && tank1.getY() == 1 && tank1.getDirection() == Main.Arena.Direction.WEST && tank1.getHealth() == 2 && tank1.isAlive()),
                   "Tank 1 is incorrectly initialized");

        assertTrue((tank2.getId() == 1 && tank2.getX() == 1 && tank2.getY() == 1 && tank2.getDirection() == Main.Arena.Direction.EAST && tank2.getHealth() == 2 && tank2.isAlive()) ||
                   (tank2.getId() == 2 && tank2.getX() == 5 && tank2.getY() == 1 && tank2.getDirection() == Main.Arena.Direction.WEST && tank2.getHealth() == 2 && tank2.isAlive()),
                   "Tank 2 is incorrectly initialized");

        // Ensure tank1 and tank2 are different
        assertNotEquals(tank1, tank2, "Tank 1 and Tank 2 should be different instances");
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

        // Create and reset an Arena
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1
        Main.Arena.Tank tank1 = arena.getTank(1);

        // Verify initial state of Tank 1
        assertEquals(1, tank1.getX(), "Tank 1 should start at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should start at y=1");
        assertEquals(Main.Arena.Direction.EAST, tank1.getDirection(), "Tank 1 should start facing EAST");

        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Arena.Direction.SOUTH, tank1.getDirection(), "Tank 1 should now face SOUTH after turning right");

        // Attempt to move Tank 1 forward
        arena.moveForward(1);

        // Verify Tank 1's position did not change
        assertEquals(1, tank1.getX(), "Tank 1's x-position should remain 1 after attempting to move into an obstacle");
        assertEquals(1, tank1.getY(), "Tank 1's y-position should remain 1 after attempting to move into an obstacle");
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

        // Create and reset an Arena
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1 and Tank 2
        Main.Arena.Tank tank1 = arena.getTank(1);
        Main.Arena.Tank tank2 = arena.getTank(2);

        // Verify initial states
        assertEquals(1, tank1.getX(), "Tank 1 should start at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should start at y=1");
        assertEquals(Main.Arena.Direction.EAST, tank1.getDirection(), "Tank 1 should start facing EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 should start with health 2");

        assertEquals(5, tank2.getX(), "Tank 2 should start at x=5");
        assertEquals(1, tank2.getY(), "Tank 2 should start at y=1");
        assertEquals(Main.Arena.Direction.WEST, tank2.getDirection(), "Tank 2 should start facing WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 should start with health 2");

        // First attack: Fire from Tank 1
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after first fire");

        // Advance projectiles three times (tick)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health after first hit
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health after first hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be 0 projectiles after first tick sequence");

        // Second attack: Fire from Tank 1
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after second fire");

        // Advance projectiles three times (tick)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's state after second hit
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after second hit");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after second hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be 0 projectiles after second tick sequence");
    }
}