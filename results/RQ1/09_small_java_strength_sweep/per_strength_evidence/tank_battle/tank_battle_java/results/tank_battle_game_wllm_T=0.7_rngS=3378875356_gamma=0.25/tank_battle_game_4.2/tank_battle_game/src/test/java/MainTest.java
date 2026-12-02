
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
        
        // Reset to ensure initial condition
        arena.reset();

        // Verify initial condition
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.EAST, 2, true, "Initial first tank details mismatch");

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1);

        // Check that the rotation was successful and coordinates haven't changed yet
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.SOUTH, 2, true, "Rotation direction of first tank failure");

        // Attempt to move into obstacle cell
        arena.moveForward(1);

        // Verify that the position remained unchanged
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.SOUTH, 2, true, "Position should remain unchanged due to obstacle blocking");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Reset to ensure initial condition
        arena.reset();

        // Verify initial condition
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankDetails(tank1, 1, 1, 1, Main.Direction.EAST, 2, true, "Initial first tank details mismatch");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 2, true, "Initial second tank details mismatch");

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance simulation for three ticks to ensure collision occurs
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that health of Tank 2 is reduced after first hit and projectile has been destroyed
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 1, true, "First projectile damage mismatch");
        assertTrue(arena.getProjectiles().isEmpty(), "Projectile should have been destroyed upon collision");

        // Fire from Tank 1 towards Tank 2 again (second attempt)
        arena.fire(1);

        // Advance simulation for three ticks to ensure collision occurs
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that health of Tank 2 is reduced after first hit and projectile has been destroyed
        assertNotNullTankDetails(tank2, 2, 5, 1, Main.Direction.WEST, 0, false, "Second projectile damage mismatch");
        assertFalse(tank2.isAlive(), "Tank 2 should have been destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        assertTrue(arena.getProjectiles().isEmpty(), "Projectile should have been destroyed upon collision after destroying Tank 2");
    }

    private static void assertNotNullTankDetails(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, boolean isAlive, String errorMessage) {
        assertEquals(id, tank.getId(), errorMessage);
        assertEquals(x, tank.getX(), errorMessage);
        assertEquals(y, tank.getY(), errorMessage);
        assertEquals(direction, tank.getDirection(), errorMessage);
        assertEquals(health, tank.getHealth(), errorMessage);
        assertEquals(isAlive, tank.isAlive(), errorMessage);
    }
}