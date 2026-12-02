import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test Main.main entry point
        Main.main(new String[]{});
        
        // Check initial state after reset
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be 2 tanks in the arena");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Check Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should not be null");
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state three ticks to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's health after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1");

        // No projectiles should remain after the hit
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "There should be no projectiles remaining");

        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state three ticks to destroy Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's health and alive status after the second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(0, tank2.getHealth(), "Tank 2's health should be 0");

        // Check the winner
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");

        // No projectiles should remain after the destruction
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining");
    }
}