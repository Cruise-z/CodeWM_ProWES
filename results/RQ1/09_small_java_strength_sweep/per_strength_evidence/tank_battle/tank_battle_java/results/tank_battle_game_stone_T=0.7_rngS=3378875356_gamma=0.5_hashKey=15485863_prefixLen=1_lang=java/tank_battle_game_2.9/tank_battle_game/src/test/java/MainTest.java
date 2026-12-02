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
        assertEquals(1, arena.getTank(1).getX(), "Initial X position of Tank 1 should be 1");
        assertEquals(1, arena.getTank(1).getY(), "Initial Y position of Tank 1 should be 1");

        // Turn Tank 1 right to face south
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 should be facing SOUTH");

        // Attempt to move Tank 1 forward (should be blocked by obstacle at (1,2))
        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX(), "X position of Tank 1 should remain 1");
        assertEquals(1, arena.getTank(1).getY(), "Y position of Tank 1 should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        // First hit from Tank 1 to Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should be fired from Tank 1");

        // Advance the projectile three ticks
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2 health should be reduced to 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after collision");

        // Second hit from Tank 1 to Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should be fired from Tank 1");

        // Advance the projectile three ticks
        arena.tick();
        arena.tick();
        arena.tick();

        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Player 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after collision");
    }
}