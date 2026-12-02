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
        // Main.main(new String[]{}) is called but we cannot test it directly in a unit test environment.
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId == -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 starts at x=1");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 starts at y=1");

        // Turn Tank 1 South
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Expected Tank 1 faces SOUTH");

        // Move forward (should be blocked by obstacle at (1,2))
        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 remains at x=1 after attempted movement");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 remains at y=1 after attempted movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        // First hit from Tank 1 to Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile fired from Tank 1");

        // Advance the projectile to Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(0, arena.getProjectiles().size(), "Expected projectile removed after hitting Tank 2");
        assertEquals(1, arena.getTank(2).getHealth(), "Expected Tank 2 health reduced to 1");

        // Second hit from Tank 1 to Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile fired from Tank 1");

        // Advance the projectile to destroy Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(0, arena.getProjectiles().size(), "Expected projectile removed after destroying Tank 2");
        assertFalse(arena.getTank(2).isAlive(), "Expected Tank 2 is dead");
        assertTrue(arena.getTank(1).isAlive(), "Expected Tank 1 remains alive");
        assertEquals(1, arena.getWinnerId(), "Expected winnerId == 1 (Tank 1 won)");
    }
}