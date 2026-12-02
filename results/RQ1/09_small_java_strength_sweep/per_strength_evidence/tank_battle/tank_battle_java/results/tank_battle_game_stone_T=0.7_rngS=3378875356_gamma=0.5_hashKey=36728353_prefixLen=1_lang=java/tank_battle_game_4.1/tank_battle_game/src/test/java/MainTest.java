import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state for each test
    }

    @Test
    public void testMainEntry() {
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1); // Turn right from EAST to SOUTH
        arena.moveForward(1); // Try to move forward which should be blocked by obstacle at (1, 2)

        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should be 1 after attempted move");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should be 1 after attempted move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from tank 1
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1) hitting tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be 1 after the first hit");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");

        // Second attack: Fire from tank 1
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1) hitting tank 2 again

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be not alive after the second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");

        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
    }
}