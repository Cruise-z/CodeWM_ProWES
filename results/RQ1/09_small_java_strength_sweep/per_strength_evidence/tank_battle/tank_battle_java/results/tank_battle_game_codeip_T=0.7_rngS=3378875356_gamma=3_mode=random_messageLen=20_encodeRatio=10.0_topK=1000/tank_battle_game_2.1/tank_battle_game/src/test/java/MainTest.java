
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntry() {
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

        // Call Main.main to test entrypoint behavior
        Main.main(new String[]{});

        // Create a new Arena
        Main.Arena arena = new Main.Arena();

        // Verify winner ID is -1
        assertEquals(-1, arena.getWinnerId(), "Expected winner ID to be -1");

        // Verify there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected exactly 2 tanks");

        // Verify tank details
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should not be null");
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 X coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 Y coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");
    }

    @Test
    public void testMovementObstacleBlocking() {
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

        // Create and reset a new Arena
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward
        arena.moveForward(1);

        // Verify Tank 1's position has not changed
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should not be null");
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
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

        // Create and reset a new Arena
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1 and advance projectile ticks
        arena.fire(1);
        arena.tick(); // (2,1)
        arena.tick(); // (3,1)
        arena.tick(); // (4,1)
        arena.tick(); // (5,1) hits Tank 2

        // Verify Tank 2 health reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        assertFalse(tank2.isAlive(), "Tank 2 should still be alive after first hit");

        // Verify no projectiles remain
        assertEquals(0, arena.getProjectiles().size(), "Expected no remaining projectiles");

        // Second attack: Fire from Tank 1 and advance projectile ticks again
        arena.fire(1);
        arena.tick(); // (2,1)
        arena.tick(); // (3,1)
        arena.tick(); // (4,1)
        arena.tick(); // (5,1) hits Tank 2

        // Verify Tank 2 is destroyed
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be 0 after second hit");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");

        // Verify no projectiles remain
        assertEquals(0, arena.getProjectiles().size(), "Expected no remaining projectiles");

        // Verify Tank 1 is the winner
        assertEquals(1, arena.getWinnerId(), "Expected Tank 1 to be the winner");
    }
}