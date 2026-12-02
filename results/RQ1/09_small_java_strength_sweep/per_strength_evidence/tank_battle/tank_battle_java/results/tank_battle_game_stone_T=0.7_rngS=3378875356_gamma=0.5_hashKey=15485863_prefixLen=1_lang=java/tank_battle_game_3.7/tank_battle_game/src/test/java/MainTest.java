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

        arena.turnRight(1); // Tank 1 turns SOUTH
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());
        
        arena.moveForward(1); // Attempt to move into (1,2) which is an obstacle
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY()); // Position should remain unchanged
    }

    @Test
    public void testProjectileHitAndWinner() {
        assertEquals(2, arena.getTank(2).getHealth());
        
        arena.fire(1); // Tank 1 fires at Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Move the projectile towards Tank 2
        }
        assertEquals(1, arena.getTank(2).getHealth());
        assertEquals(1, arena.getProjectiles().size());
        
        arena.fire(1); // Tank 1 fires again at Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Move the projectile towards Tank 2
        }
        assertEquals(0, arena.getTank(2).getHealth());
        assertFalse(arena.getTank(2).isAlive());
        
        assertEquals(1, arena.getWinnerId());
        assertTrue(arena.getProjectiles().isEmpty());
    }
}