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
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());

        arena.turnRight(1); // Change direction to SOUTH
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());

        arena.moveForward(1); // Attempt to move into obstacle at (1,2)
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY()); // Position should remain unchanged
    }

    @Test
    public void testProjectileHitAndWinner() {
        assertEquals(2, arena.getTank(2).getHealth());
        assertTrue(arena.getTank(2).isAlive());
        assertEquals(2, arena.getTanks().size());
        assertEquals(0, arena.getProjectiles().size());
        assertEquals(-1, arena.getWinnerId());

        // First hit
        arena.fire(1); // Tank 1 fires
        assertEquals(1, arena.getProjectiles().size());
        
        arena.tick(); // Move projectile one step
        assertEquals(1, arena.getProjectiles().size());
        
        arena.tick(); // Move projectile two steps
        assertEquals(1, arena.getProjectiles().size());
        
        arena.tick(); // Move projectile into Tank 2
        assertEquals(1, arena.getTank(2).getHealth());
        assertEquals(1, arena.getTanks().size());
        assertEquals(0, arena.getProjectiles().size());
        
        assertFalse(arena.getTank(2).isAlive());
        
        // Second hit
        arena.fire(1); // Tank 1 fires again
        assertEquals(1, arena.getProjectiles().size());
        
        arena.tick(); // Move projectile one step
        assertEquals(1, arena.getProjectiles().size());
        
        arena.tick(); // Move projectile two steps
        assertEquals(1, arena.getProjectiles().size());
        
        arena.tick(); // Move projectile into already destroyed Tank 2
        assertEquals(1, arena.getTanks().size());
        assertEquals(0, arena.getProjectiles().size());
        
        assertEquals(1, arena.getWinnerId());
    }
}