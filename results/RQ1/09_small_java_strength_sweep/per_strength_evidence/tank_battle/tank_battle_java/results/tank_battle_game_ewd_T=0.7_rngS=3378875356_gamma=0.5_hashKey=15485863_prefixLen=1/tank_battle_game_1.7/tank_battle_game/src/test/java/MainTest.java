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
        // Main.main(new String[]{}); // This line is just for demonstration; actual execution is outside test scope.
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Initial state: Tank 1 at (1,1) facing EAST; obstacle at (1,2)
        arena.turnRight(1); // Now facing SOUTH
        arena.moveForward(1); // Attempt to move into (1,2), which is an obstacle
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position should remain unchanged
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Initial state: Tank 1 at (1,1) facing EAST; Tank 2 at (5,1) facing WEST; both with health 2
        // First hit
        arena.fire(1); // Projectile fired from (2,1) towards (5,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) where Tank 2 is located
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth()); // Tank 2 health reduced to 1
        assertEquals(0, arena.getProjectiles().size()); // Projectile should be removed after collision

        // Second hit
        arena.fire(1); // Projectile fired from (2,1) towards (5,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) where Tank 2 is located again
        assertFalse(tank2.isAlive()); // Tank 2 destroyed
        assertEquals(-1, tank2.getHealth()); // Tank 2 health should be non-positive
        assertEquals(1, arena.getWinnerId()); // Tank 1 wins
        assertEquals(0, arena.getProjectiles().size()); // Projectile should be removed after collision
    }
}