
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
        arena.turnRight(1); // Tank 1 now faces SOUTH
        arena.moveForward(1); // Attempt to move into (1,2) which is an obstacle

        // Verify that Tank 1's position remains unchanged
        assertEquals(1, arena.getTank(1).getX(), "Tank 1's x-coordinate should be unchanged");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1's y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        arena.fire(1); // Tank 1 fires a projectile towards Tank 2

        // Advance the game ticks to simulate the projectile hitting Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2's health is reduced to 1
        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2's health should be reduced to 1");

        // Verify that no projectiles remain in the arena
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty");

        // Fire another projectile to destroy Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2 is destroyed and Tank 1 is the winner
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");

        // Verify that no projectiles remain in the arena
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty");
    }
}