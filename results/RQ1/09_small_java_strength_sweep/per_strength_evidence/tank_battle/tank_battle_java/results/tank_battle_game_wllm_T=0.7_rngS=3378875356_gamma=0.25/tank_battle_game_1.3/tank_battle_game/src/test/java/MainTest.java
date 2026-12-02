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

        // Check each tank's initial state
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 initial health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive initially");

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial x-coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial y-coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 initial health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into an obstacle
        arena.moveForward(1);

        // Verify Tank 1's position remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1 after attempted move into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1 after attempted move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the simulation three ticks to allow the projectile to reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify the state after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after collision");

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the simulation three ticks to allow the projectile to reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify the state after second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after collision");
    }
}