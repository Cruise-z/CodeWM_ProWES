import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Validate default state.
        assertEquals(-1, arena.getWinnerId(), "WinnerId should be -1 after initialization");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks after initialization");

        // Validate tank details.
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);
        assertEquals(1, tank1.getId(), "First tank should have id 1");
        assertEquals(5, tank2.getId(), "Second tank should have id 2");
        assertEquals(2, tank1.getHealth(), "First tank should have health 2");
        assertEquals(2, tank2.getHealth(), "Second tank should have health 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default initial state.
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH.
        arena.turnRight(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should be facing SOUTH after turning right");

        // Attempt to move forward, which should block due to obstacle at (1,2).
        arena.moveForward(1);
        tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default initial state.
        arena.reset();

        // First attack from Tank 1 to Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate state after first hit.
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        assertEquals(0, projectiles.size(), "No projectiles should remain after collision");

        // Second attack from Tank 1 to Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate state after second hit.
        tank2 = arena.getTank(2);
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        assertEquals(1, winnerId, "WinnerId should be 1 after Tank 2 is destroyed");
        assertEquals(0, projectiles.size(), "No projectiles should remain after collision");

        // Validate tank details.
        Main.Tank tank1 = arena.getTank(1);
        assertTrue(tank1.isAlive(), "Tank 1 should remain alive");
    }
}