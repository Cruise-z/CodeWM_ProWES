import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure consistent initial state
    }

    @Test
    public void testMainEntry() {
        // Test entrypoint behavior
        Main.main(new String[]{});

        // Re-establish the arena after Main.main() since it does not leave state
        arena = new Main.Arena();
        arena.reset();

        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "Should have 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 to face SOUTH and try to move forward into obstacle at (1,2)
        arena.turnRight(1); // Tank 1 turns RIGHT from EAST to SOUTH
        arena.moveForward(1); // Move Tank 1 forward

        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain 1");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");

        // Second attack: Fire from Tank 1 to destroy Tank 2
        arena.fire(1); // Spawn projectile from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");

        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
    }
}