import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Main.main(new String[]{}); // This line can't be tested directly in this unit test setup
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Initial state: Tank 1 at (1,1), facing EAST. Obstacle at (1,2).
        arena.turnRight(1); // Now facing SOUTH
        arena.moveForward(1); // Attempt to move into (1,2), which is an obstacle
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position should remain unchanged
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Initial state: Tank 1 at (1,1) facing EAST, Tank 2 at (5,1) facing WEST.
        // First attack: Fire projectile from Tank 1 and tick to hit Tank 2
        arena.fire(1); // Projectile at (2,1)
        arena.tick(); // Projectile at (3,1)
        arena.tick(); // Projectile at (4,1)
        arena.tick(); // Projectile at (5,1) hits Tank 2
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size()); // Projectile removed after collision

        // Second attack: Fire projectile from Tank 1 and tick to destroy Tank 2
        arena.fire(1); // Projectile at (2,1)
        arena.tick(); // Projectile at (3,1)
        arena.tick(); // Projectile at (4,1)
        arena.tick(); // Projectile at (5,1) hits Tank 2
        assertEquals(0, tank2.getHealth());
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId()); // Tank 1 wins
        assertEquals(0, projectiles.size()); // Projectile removed after collision
    }
}