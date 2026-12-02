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
        assertEquals(2, arena.getTanks().size(), "There should be exactly two tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        // Move Tank 1 forward (attempt to move into (1,2))
        arena.moveForward(1);

        // Assert position unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X position should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        // First attack: Fire from Tank 1
        arena.fire(1);
        // Advance projectiles three times
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        // Observe state: Tank 2 health should be 1, no projectiles left
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after one hit");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain");

        // Second attack: Fire from Tank 1
        arena.fire(1);
        // Advance projectiles three times
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        // Observe state: Tank 2 should be dead, winner should be Tank 1, no projectiles left
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after two hits");
        assertTrue(arena.getWinnerId() == 1, "Winner id should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain");
    }
}