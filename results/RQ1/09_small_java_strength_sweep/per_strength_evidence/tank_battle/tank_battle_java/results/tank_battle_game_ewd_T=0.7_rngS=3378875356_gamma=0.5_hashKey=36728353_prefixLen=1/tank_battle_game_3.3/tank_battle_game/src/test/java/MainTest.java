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
        arena.reset(); // Ensure a fresh state for each test
    }

    @Test
    public void testMainEntry() {
        new Main.MainEntry(); // Simulate calling the main method
        arena = new Main.Arena(); // Construct a fresh Arena instance
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have 2 tanks initially");
        assertTrue(arena.getTank(1).isAlive(), "Tank 1 should be alive initially");
        assertTrue(arena.getTank(2).isAlive(), "Tank 2 should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 into the obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain at 1");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        arena.fire(1); // Tank 1 fires a projectile at Tank 2
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1");

        arena.fire(1); // Tank 1 fires a projectile at Tank 2 again
        arena.tick(); // Advance the projectile to (5,1)
        arena.tick(); // Advance the projectile to (5,1), hitting Tank 2

        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "All projectiles should be removed");
    }

    private static class MainEntry {
        public MainEntry() {
            Main.main(new String[]{});
        }
    }
}