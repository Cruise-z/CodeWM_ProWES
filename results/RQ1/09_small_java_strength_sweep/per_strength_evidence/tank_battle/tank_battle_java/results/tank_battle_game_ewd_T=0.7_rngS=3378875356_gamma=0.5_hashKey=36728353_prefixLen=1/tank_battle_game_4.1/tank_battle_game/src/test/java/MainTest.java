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
        arena = new Main.Arena();
        List<Main.Tank> tanks = arena.getTanks();
        int winnerId = arena.getWinnerId();

        assertEquals(2, tanks.size(), "Two tanks should be present in the default fixture.");
        assertEquals(-1, winnerId, "No tank should be a winner at the start of the game.");
    }

    @Test
    void testMovementObstacleBlocking() {
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Try to move Tank 1 into the obstacle at (1,2)

        int x = arena.getTank(1).getX();
        int y = arena.getTank(1).getY();

        assertEquals(1, x, "X coordinate of Tank 1 should remain unchanged at 1 after attempting to move into the obstacle.");
        assertEquals(1, y, "Y coordinate of Tank 1 should remain unchanged at 1 after attempting to move into the obstacle.");
    }

    @Test
    void testProjectileHitAndWinner() {
        arena.fire(1); // Tank 1 fires a projectile at Tank 2
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)

        int healthTank2 = arena.getTank(2).getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        assertEquals(1, healthTank2, "Health of Tank 2 should be reduced by 1 after the first hit.");
        assertTrue(arena.getTank(2).isAlive(), "Tank 2 should be alive after the first hit.");
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision.");

        arena.fire(1); // Tank 1 fires a projectile at Tank 2 again
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)

        boolean isTank2Alive = arena.getTank(2).isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        assertFalse(isTank2Alive, "Tank 2 should be destroyed after the second hit.");
        assertEquals(1, winnerId, "Winner ID should be 1 (Tank 1).");
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision.");
    }
}