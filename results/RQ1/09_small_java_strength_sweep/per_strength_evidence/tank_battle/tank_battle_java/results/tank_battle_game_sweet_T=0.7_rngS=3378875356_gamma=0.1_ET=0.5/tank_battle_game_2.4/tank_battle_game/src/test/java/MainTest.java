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
        // Construct a fresh Arena via A02
        Main.Arena testArena = new Main.Arena();
        
        // Verify getWinnerId() returns -1
        assertEquals(-1, testArena.getWinnerId(), "Initial winner id should be -1");
        
        // Verify getTanks().size() returns 2
        List<Main.Tank> tanks = testArena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset arena to default fixture
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena to default fixture
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance projectiles for three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1 and no projectiles remain
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining");

        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance projectiles for three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed, Tank 1 is the winner, and no projectiles remain
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertTrue(arena.getTank(1).isAlive(), "Tank 1 should be alive");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining");
    }
}