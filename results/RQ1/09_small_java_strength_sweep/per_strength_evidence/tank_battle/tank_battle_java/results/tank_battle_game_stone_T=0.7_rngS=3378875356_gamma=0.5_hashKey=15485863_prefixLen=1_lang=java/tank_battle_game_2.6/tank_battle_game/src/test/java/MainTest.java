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
        // Main.main(new String[]{}); // This line can't be tested directly in this unit test setup
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at the start");
        assertEquals(2, arena.getTanks().size(), "There should be 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.turnRight(1); // Tank 1 turns SOUTH
        arena.moveForward(1); // Tank 1 attempts to move forward to (1,2), which is an obstacle
        assertEquals(1, arena.getTank(1).getX(), "X-coordinate should remain 1");
        assertEquals(1, arena.getTank(1).getY(), "Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // First hit
        arena.fire(1); // Tank 1 fires
        arena.tick(); // Projectile moves to (2,1)
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile hits Tank 2
        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2 health should be reduced to 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed");

        // Second hit
        arena.fire(1); // Tank 1 fires again
        arena.tick(); // Projectile moves to (2,1)
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile hits Tank 2
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed");
        assertTrue(arena.getTanks().size() == 1, "Only one tank should be alive");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
    }
}