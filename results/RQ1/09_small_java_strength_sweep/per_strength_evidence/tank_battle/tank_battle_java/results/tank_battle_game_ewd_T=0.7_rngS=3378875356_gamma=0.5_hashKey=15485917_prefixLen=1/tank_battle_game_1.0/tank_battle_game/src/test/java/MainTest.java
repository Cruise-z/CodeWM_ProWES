import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it constructs an Arena and returns without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Validate default deterministic state
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");

        // Verify initial state of tanks
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial X should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial Y should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");
        assertEquals(Main.Arena.INITIAL_TANK_HEALTH, tank1.getHealth(), "Tank 1 initial health should be " + Main.Arena.INITIAL_TANK_HEALTH);

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial X should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial Y should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");
        assertEquals(Main.Arena.INITIAL_TANK_HEALTH, tank2.getHealth(), "Tank 2 initial health should be " + Main.Arena.INITIAL_TANK_HEALTH);
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");

        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should now face SOUTH");

        // Attempt to move Tank 1 forward into obstacle at (1,2)
        arena.moveForward(1);
        assertEquals(1, tank1.getX(), "Tank 1 X should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y should remain 1");

        // Verify Tank 1 state remains unchanged
        assertTrue(tank1.isAlive(), "Tank 1 should still be alive");
        assertEquals(Main.Arena.INITIAL_TANK_HEALTH, tank1.getHealth(), "Tank 1 health should remain " + Main.Arena.INITIAL_TANK_HEALTH);
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1 and Tank 2
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "Exactly one projectile should be spawned");

        // Advance the game state by 3 ticks to hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health after the first hit
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive");

        // Verify projectile is removed after hitting Tank 2
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2");

        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "Exactly one projectile should be spawned again");

        // Advance the game state by 3 ticks to destroy Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's state after the second hit
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be reduced to 0");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");

        // Verify Tank 1 is the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");

        // Verify projectile is removed after hitting and destroying Tank 2
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting and destroying Tank 2");
    }
}