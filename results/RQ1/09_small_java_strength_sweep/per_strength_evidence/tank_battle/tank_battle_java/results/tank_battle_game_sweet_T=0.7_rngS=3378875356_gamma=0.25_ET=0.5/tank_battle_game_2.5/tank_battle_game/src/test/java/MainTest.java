import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method
        Main.main(new String[]{});

        // Construct a fresh Arena
        Main.Arena arena = new Main.Arena();

        // Verify initial state
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks initially");

        // Check tank details
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial X coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial Y coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 initial health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive initially");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial X coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial Y coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 initial health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive initially");

        // Check projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into an obstacle
        arena.moveForward(1);

        // Verify position remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game tick three times
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify first hit: Tank 2 health reduced to 1, no projectiles
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles after first hit");

        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);

        // Advance the game tick three times
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify second hit: Tank 2 destroyed, Tank 1 winner, no projectiles
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles after second hit");
    }

    private void assertNotNull(Main.Tank tank, String message) {
        if (tank == null) {
            throw new AssertionError(message);
        }
    }
}