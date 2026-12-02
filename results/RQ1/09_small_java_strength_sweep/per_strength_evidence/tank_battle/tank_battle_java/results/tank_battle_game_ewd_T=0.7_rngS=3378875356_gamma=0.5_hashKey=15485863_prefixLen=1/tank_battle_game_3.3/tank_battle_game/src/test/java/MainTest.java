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
        // Main.main(new String[]{}) is called but we cannot test it directly in this context.
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Initial state: Tank 1 at (1,1) facing EAST
        arena.turnRight(1); // Now facing SOUTH
        arena.moveForward(1); // Attempt to move into (1,2), which is an obstacle
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Initial state: Tank 1 at (1,1) facing EAST, Tank 2 at (5,1) facing WEST
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1) where Tank 2 is
        assertEquals(1, arena.getTank(2).getHealth());
        assertTrue(arena.getTank(2).isAlive());
        assertEquals(0, arena.getProjectiles().size());

        arena.fire(1); // Spawn another projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1) where Tank 2 is
        assertEquals(0, arena.getTank(2).getHealth());
        assertFalse(arena.getTank(2).isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}