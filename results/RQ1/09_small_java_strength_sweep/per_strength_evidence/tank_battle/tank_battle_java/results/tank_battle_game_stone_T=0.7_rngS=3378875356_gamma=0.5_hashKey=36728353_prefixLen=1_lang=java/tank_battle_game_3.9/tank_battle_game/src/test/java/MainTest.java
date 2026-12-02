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

        // Turn Tank 1 south from EAST and try to move forward into obstacle at (1,2)
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 forward

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x coordinate should remain 1 after attempting to move into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1's y coordinate should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state for the test

        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile from Tank 1
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)
        arena.tick(); // Advance the projectile to (5,1) hitting Tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after the first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after the first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");

        // Second attack: Fire from Tank 1 to destroy Tank 2
        arena.fire(1); // Spawn projectile from Tank 1
        arena.tick(); // Advance the projectile to (2,1)
        arena.tick(); // Advance the projectile to (3,1)
        arena.tick(); // Advance the projectile to (4,1)
        arena.tick(); // Advance the projectile to (5,1) hitting and destroying Tank 2

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit");
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner should be Tank 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
    }

    private static class MainEntry {
        public static void main(String[] args) {
            Main.main(args);
        }
    }
}