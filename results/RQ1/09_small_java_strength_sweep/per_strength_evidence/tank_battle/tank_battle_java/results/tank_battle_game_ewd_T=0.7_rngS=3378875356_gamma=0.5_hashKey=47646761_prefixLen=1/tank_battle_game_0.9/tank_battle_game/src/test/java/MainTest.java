import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test method: testMainEntry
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

        // Call Main.main, which constructs an Arena
        Main.main(new String[]{});

        // Create a new Arena instance
        Main.Arena arena = new Main.Arena();

        // Assert the expected conditions
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 at initialization");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at initialization");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test method: testMovementObstacleBlocking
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

        // Create a new Arena instance
        Main.Arena arena = new Main.Arena();

        // Reset the arena to default fixture
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward (should be blocked by obstacle)
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test method: testProjectileHitAndWinner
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

        // Create a new Arena instance
        Main.Arena arena = new Main.Arena();

        // Reset the arena to default fixture
        arena.reset();

        // First attack: Fire from Tank 1 and advance projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's health after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack: Fire from Tank 1 and advance projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's state and winner after second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}