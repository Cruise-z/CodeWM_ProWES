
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

        // Verify that the position of Tank 1 is unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.SOUTH, 2, true, "First tank details mismatch after blocked move attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Reset to ensure initial state is properly set
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1); // This creates a projectile at (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile 3 steps: to (2,1)->(3,1)->(4,1)->(5,1)
        }
        
        // Verify details of the tanks and projectile after first hit attempt
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 1, true, "Second tank details mismatch after first hit attempt");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after first hit attempt");
        assertFalse(tank2.isAlive(), "Second tank should have taken damage and be non-alive");
        
        // Repeat the attack to destroy the second tank
        arena.fire(1); // This creates another projectile at (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile 3 steps: to (2,1)->(3,1)->(4,1)->(5,1)
        }
        
        // Verify details of the tanks and projectile after second hit attempt
        Main.Tank updatedTank2 = arena.getTank(2);
        assertNotNullTankDetails(updatedTank2, 2, 5, 1, Main.Direction.WEST, 0, false, "Second tank details mismatch after second hit attempt");
        List<Main.Projectile> updatedProjectiles = arena.getProjectiles();
        assertEquals(0, updatedProjectiles.size(), "No projectiles should remain after second hit attempt");
        assertFalse(updatedTank2.isAlive(), "Second tank should have been destroyed");
        Main.Tank updatedTank1 = arena.getTank(1);
        assertNotNullTankDetails(updatedTank1, 1, 1, 1, Main.Direction.EAST, 2, true, "First tank details mismatch after second hit attempt");
        assertEquals(1, arena.getWinnerId(), "First tank should be the winner with second tank destroyed");
    }

    private static void assertNotNullTankDetails(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, boolean isAlive, String errorMessage) {
        assertNotNullTankField(tank, id, tank::getId, "id", errorMessage);
        assertNotNullTankField(tank, x, tank::getX, "x", errorMessage);
        assertNotNullTankField(tank, y, tank::getY, "y", errorMessage);
        assertNotNullTankField(tank, direction, tank::getDirection, "direction", errorMessage);
        assertNotNullTankField(tank, health, tank::getHealth, "health", errorMessage);
        assertNotNullTankField(tank, isAlive, tank::isAlive, "isAlive", errorMessage);
    }

    private static <T> void assertNotNullTankField(Main.Tank tank, T expectedValue, java.util.function.Function<Main.Tank, T> actualValueFn, String fieldName, String errorMessage) {
        T actualValue = actualValueFn.apply(tank);
        assertEquals(expectedValue, actualValue, errorMessage + ": Expected " + fieldName + "=" + expectedValue + ", but found " + fieldName + "=" + actualValue);
    }
}