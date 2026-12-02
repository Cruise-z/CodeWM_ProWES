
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
        // Tick the arena to move the projectile
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2 has taken 1 damage and projectile is removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Tick the arena to move the projectile again
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2 is destroyed and projectile is removed
        tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth());
        assertFalse(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        // Verify that Tank 1 is declared the winner
        assertEquals(1, arena.getWinnerId());
    }
}