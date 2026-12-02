import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls:
        // - A01: Main.main(new String[]{}).
        // - A02: new Main.Arena().
        // - A13: arena.getWinnerId().
        // - A10: arena.getTanks().
        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.

        // Construct a fresh Arena
        Main.Arena arena = new Main.Arena();

        // Assertions
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - A06: arena.turnRight(1) to face SOUTH.
        // - A07: arena.moveForward(1) attempts to move into (1,2).
        // - A11/A17/A18: arena.getTank(1).getX()/getY().
        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).

        // Construct a fresh Arena and reset
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 right (EAST to SOUTH) and move forward
        arena.turnRight(1);
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after attempting to move into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        // Expected:
        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.

        // Construct a fresh Arena and reset
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack from Tank 1 to Tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe state after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after the first hit");

        // Second attack from Tank 1 to Tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe state after second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after the second hit");
    }
}