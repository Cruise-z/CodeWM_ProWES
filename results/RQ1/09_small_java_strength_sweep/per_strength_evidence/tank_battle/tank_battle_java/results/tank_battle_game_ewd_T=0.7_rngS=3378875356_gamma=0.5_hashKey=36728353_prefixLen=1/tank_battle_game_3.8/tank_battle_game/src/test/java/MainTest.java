import static org.junit.jupiter.api.Assertions.assertEquals;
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
        arena.reset(); // Ensure a fresh state for each test
    }

    @Test
    public void testMainEntry() {
        new Main.MainEntry(); // Simulate calling the main method
        arena = new Main.Arena();
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 at the start");
        assertEquals(2, tanks.size(), "Two tanks should be present initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Try to move Tank 1 into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain unchanged");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state

        // First attack: Fire from Tank 1
        arena.fire(1); // Spawn projectile from Tank 1 at (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hits Tank 2

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced by 1 after the first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after the first hit");
        assertTrue(projectiles.isEmpty(), "Projectiles list should be empty after collision");

        // Second attack: Fire from Tank 1 again
        arena.fire(1); // Spawn projectile from Tank 1 at (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hits Tank 2

        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after Tank 2 is destroyed");
        assertTrue(projectiles.isEmpty(), "Projectiles list should be empty after collision");
    }

    private static class MainEntry {
        public MainEntry() {
            Main.main(new String[]{});
        }
    }
}