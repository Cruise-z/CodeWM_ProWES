import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state before each test
    }

    @Test
    void testMainEntry() {
        // Given the setup, calling Main.main should not throw exceptions and leave no unintended state
        Main.main(new String[]{});
        arena = new Main.Arena(); // Re-instantiate to verify post-main state
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();
        
        // Then
        assertEquals(-1, winnerId, "Initial winnerId should be -1 (no winner)");
        assertEquals(2, tanks.size(), "Two tanks should be present in the default setup");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Given the setup, turn Tank 1 to face south, and try to move forward which should be blocked by an obstacle at (1, 2)
        arena.turnRight(1); // Turn Tank 1 to south (facing (1, 2))
        arena.moveForward(1); // Move Tank 1 forward

        // Then
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain at 1 after blocked movement");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain at 1 after blocked movement");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Given the setup, fire from Tank 1 to hit Tank 2 with two projectiles

        // First projectile hit
        arena.fire(1); // Spawn projectile from Tank 1
        arena.tick(); // Move projectile (to (2, 1))
        arena.tick(); // Move projectile (to (3, 1))
        arena.tick(); // Move projectile (to (4, 1)) which collides with Tank 2

        // Then
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after first hit");
        assertEquals(2, tank2.getHealth(), "Health of Tank 2 should be reduced by 1 to 2");
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");

        // Reset Tank 2 health to continue test
        tank2.health = 2;

        // Second projectile hit
        arena.fire(1); // Spawn projectile from Tank 1
        arena.tick(); // Move projectile (to (2, 1))
        arena.tick(); // Move projectile (to (3, 1))
        arena.tick(); // Move projectile (to (4, 1)) which collides with Tank 2

        // Then
        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after second hit");
        assertEquals(0, tank2.getHealth(), "Health of Tank 2 should be reduced by 1 to 0");
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner should be Tank 1 after destroying Tank 2");
    }
}