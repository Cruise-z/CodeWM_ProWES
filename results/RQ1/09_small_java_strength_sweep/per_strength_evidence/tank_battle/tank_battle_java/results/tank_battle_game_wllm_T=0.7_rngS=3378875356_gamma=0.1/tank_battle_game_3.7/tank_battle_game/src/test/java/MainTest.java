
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

        // Move Tank 1 forward, which should block at the obstacle at (1,2)
        arena.moveForward(1);

        // Verify that Tank 1 remains at the original position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena to ensure default state
        arena.reset();

        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game state by three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 has taken 1 damage and projectile has been removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game state by three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 has been destroyed, tank 1 is declared the winner, and projectile has been removed
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}