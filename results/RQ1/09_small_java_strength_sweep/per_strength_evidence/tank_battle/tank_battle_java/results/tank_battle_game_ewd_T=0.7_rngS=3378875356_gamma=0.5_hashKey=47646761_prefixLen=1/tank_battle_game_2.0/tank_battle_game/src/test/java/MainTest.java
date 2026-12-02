
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.isAlive(), "Both tanks should be alive at reset");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        arena.turnRight(1); // Tank 1 now faces SOUTH (down)
        arena.moveForward(1); // Attempt to move into (1,2) which is an obstacle

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should be unchanged");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        arena.fire(1); // Fire projectile from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)
        arena.tick(); // Advance projectile to (5,1) where Tank 2 is located

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1");

        arena.fire(1); // Fire another projectile from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)
        arena.tick(); // Advance projectile to (5,1) where Tank 2 is located again

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty");
    }
}