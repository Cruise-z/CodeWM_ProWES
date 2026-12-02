import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        // Validate default deterministic state (winner=-1, two tanks)
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1); // A06: turnRight
        // Move Tank 1 forward
        arena.moveForward(1); // A07: moveForward

        // Assert position unchanged
        Main.Tank tank1 = arena.getTank(1); // A11: getTank
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        // First attack from Tank 1 to Tank 2
        arena.fire(1); // A08: fire
        // Advance projectiles three times
        arena.tick(); // A09: tick
        arena.tick();
        arena.tick();

        // Observe state after first hit
        Main.Tank tank2 = arena.getTank(2); // A11: getTank
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2's health should be 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack from Tank 1 to Tank 2
        arena.fire(1); // A08: fire
        // Advance projectiles three times
        arena.tick(); // A09: tick
        arena.tick();
        arena.tick();

        // Observe state after second hit
        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should not be alive");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}