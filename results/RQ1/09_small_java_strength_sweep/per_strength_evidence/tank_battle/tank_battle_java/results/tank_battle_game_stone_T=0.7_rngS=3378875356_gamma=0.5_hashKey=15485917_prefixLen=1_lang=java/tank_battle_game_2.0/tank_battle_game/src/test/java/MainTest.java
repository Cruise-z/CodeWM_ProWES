import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it runs without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Validate default state
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "Default fixture should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into obstacle at (1,2)
        arena.moveForward(1);

        // Validate position unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1
        arena.fire(1);
        // Advance project tile three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertTrue(projectiles.isEmpty(), "Projectiles list should be empty after hitting tank");

        // Fire from Tank 1 again
        arena.fire(1);
        // Advance project tile three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate after second hit
        assertNotNull(tank2, "Tank 2 should still exist");
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after tank 2 is destroyed");
        assertTrue(projectiles.isEmpty(), "Projectiles list should be empty after hitting tank and destroying it");
    }
}