
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Check that Main.main does not throw exceptions implicitly here, though there's no explicit assertion
        
        // Verify winner state is -1 initially
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        
        // Verify there are two tanks in the arena initially
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in the arena initially");
        
        // Verify details of the tanks
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.EAST, 2, true, "First tank details mismatch");
        
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 2, true, "Second tank details mismatch");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Reset to ensure initial state is properly set
        arena.reset();

        // Rotate Tank 1 from EAST to SOUTH then move forward
        arena.turnRight(1);  // This rotates Tank 1 to SOUTH
        arena.moveForward(1); // This attempts to move into (1,2) which is obstructed

        // Verify that Tank 1 is still at the same position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.SOUTH, 2, true, "Tank 1 details mismatch after blocked move attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Reset to ensure initial state is properly set
        arena.reset();

        // First shot to damage Tank 2
        arena.fire(1);  // This fires from Tank 1 towards (2,1)
        for (int i = 0; i < 4; i++) {
            arena.tick(); // Advance four ticks to ensure projectile hits at (5,1)
        }

        // Verify details of the tanks
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 1, true, "Tank 2 health mismatch after first hit");

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles expected");

        // Second shot to destroy Tank 2
        arena.fire(1);  // This fires from Tank 1 towards (2,1)
        for (int i = 0; i < 4; i++) {
            arena.tick(); // Advance four ticks to ensure projectile hits at (5,1)
        }

        // Verify details of the tanks
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 0, false, "Tank 2 health mismatch after second hit and destruction");

        // Verify no active projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles expected");

        // Verify winner state is 1 (Tank 1 is the survivor)
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
    }

    private static void assertNotNullTankDetails(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, boolean isAlive, String errorMessage) {
        assertNotNullTankDetail("id", id, tank.getId(), errorMessage);
        assertNotNullTankDetail("x", x, tank.getX(), errorMessage);
        assertNotNullTankDetail("y", y, tank.getY(), errorMessage);
        assertNotNullTankDetail("direction", direction, tank.getDirection(), errorMessage);
        assertNotNullTankDetail("health", health, tank.getHealth(), errorMessage);
        assertNotNullTankDetail("alive", isAlive, tank.isAlive(), errorMessage);
    }

    private static <T> void assertNotNullTankDetail(String field, T expected, T actual, String errorMessage) {
        assertEquals(expected, actual, field + ": " + errorMessage);
    }
}