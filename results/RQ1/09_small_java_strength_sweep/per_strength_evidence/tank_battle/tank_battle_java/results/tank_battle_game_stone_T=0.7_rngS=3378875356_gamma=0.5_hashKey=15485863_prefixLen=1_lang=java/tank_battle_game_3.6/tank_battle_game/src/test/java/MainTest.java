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
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId to be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 X coordinate to be 1 at reset");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 Y coordinate to be 1 at reset");

        arena.turnRight(1); // Change direction to SOUTH
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Expected Tank 1 direction to be SOUTH after turning right");

        arena.moveForward(1); // Attempt to move into obstacle at (1, 2)
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 X coordinate to be 1 after attempted movement");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 Y coordinate to be 1 after attempted movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();
        assertEquals(2, arena.getTank(2).getHealth(), "Expected Tank 2 health to be 2 at reset");

        arena.fire(1); // Tank 1 fires at Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile to Tank 2
        }
        assertEquals(1, arena.getTank(2).getHealth(), "Expected Tank 2 health to be 1 after first hit");
        assertTrue(arena.getProjectiles().isEmpty(), "Expected projectile list to be empty after collision");

        arena.fire(1); // Tank 1 fires again at Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile to Tank 2
        }
        assertEquals(0, arena.getTank(2).getHealth(), "Expected Tank 2 health to be 0 after second hit");
        assertFalse(arena.getTank(2).isAlive(), "Expected Tank 2 to be dead after second hit");
        assertTrue(arena.getProjectiles().isEmpty(), "Expected projectile list to be empty after collision");

        assertEquals(1, arena.getWinnerId(), "Expected Tank 1 to be the winner after destroying Tank 2");
    }
}