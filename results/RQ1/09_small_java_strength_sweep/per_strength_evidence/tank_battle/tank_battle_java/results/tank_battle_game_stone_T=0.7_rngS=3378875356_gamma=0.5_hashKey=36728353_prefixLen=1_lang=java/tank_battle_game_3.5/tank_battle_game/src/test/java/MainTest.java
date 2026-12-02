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
        arena = new Main.Arena(); // Construct a fresh Arena
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have two tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state for the test
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 forward into the obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain 1");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state for the test
        arena.fire(1); // Fire a projectile from Tank 1
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)
        arena.tick(); // Advance the projectile to (5,1) and hit Tank 2
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1 after the first hit");
        assertEquals(0, projectiles.size(), "All projectiles should be removed after collision");
        
        arena.fire(1); // Fire another projectile from Tank 1
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)
        arena.tick(); // Advance the projectile to (5,1) and hit Tank 2 again
        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, projectiles.size(), "All projectiles should be removed after collision");
    }

    private static class MainEntry {
        public MainEntry() {
            Main.main(new String[]{});
        }
    }
}