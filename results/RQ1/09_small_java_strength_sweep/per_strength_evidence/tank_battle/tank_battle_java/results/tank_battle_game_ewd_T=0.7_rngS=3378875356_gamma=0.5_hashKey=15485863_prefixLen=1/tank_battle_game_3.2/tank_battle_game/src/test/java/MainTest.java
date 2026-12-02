import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        // Construct a fresh Arena via A02
        arena = new Main.Arena();
        
        // A13 = public int getWinnerId() returns -1
        assertEquals(-1, arena.getWinnerId());

        // A10 = public java.util.List<Main.Tank> getTanks() returns list of size 2
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Initial state: Fresh Arena with reset default fixture
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        
        // A06 = public void turnRight(int tankId) to face SOUTH
        arena.turnRight(1);

        // A07 = public void moveForward(int tankId) attempts to move into (1,2)
        arena.moveForward(1);

        // A11/A17/A18 = arena.getTank(1).getX()/getY() returns position (1,1) unchanged
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Initial state: Fresh Arena with reset default fixture
        assertEquals(2, arena.getTank(1).getHealth());
        assertEquals(2, arena.getTank(2).getHealth());
        
        // First attack: A08 = public void fire(int tankId); then A09 = public void tick() three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // A11/A20: tank 2 health should be reduced to 1
        assertEquals(1, arena.getTank(2).getHealth());
        
        // Projectiles should be removed
        assertTrue(arena.getProjectiles().isEmpty());
        
        // Second attack: A08 = public void fire(int tankId); then A09 = public void tick() three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // A11/A21: tank 2 isAlive should be false
        assertFalse(arena.getTank(2).isAlive());
        
        // A13 = public int getWinnerId() returns 1 (Tank 1 wins)
        assertEquals(1, arena.getWinnerId());

        // Projectiles should be removed
        assertTrue(arena.getProjectiles().isEmpty());
    }

    private void assertFalse(boolean condition) {
        assertTrue(!condition);
    }
}