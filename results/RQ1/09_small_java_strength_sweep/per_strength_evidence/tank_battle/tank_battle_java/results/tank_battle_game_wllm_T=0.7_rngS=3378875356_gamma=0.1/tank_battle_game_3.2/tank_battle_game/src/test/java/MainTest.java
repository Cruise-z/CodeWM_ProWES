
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
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Constructing a fresh Arena should result in a winnerId of -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset arena to ensure default state
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1, 2)
        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena to ensure default state
        arena.reset();

        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());

        // Advance the projectiles for three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 health is reduced by 1 after first hit and projectile is removed
        assertEquals(1, arena.getTank(2).getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());

        // Advance the projectiles for three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 health is reduced to 0, it is destroyed, and Tank 1 becomes the winner
        assertFalse(arena.getTank(2).isAlive());
        assertTrue(arena.getTank(1).isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}