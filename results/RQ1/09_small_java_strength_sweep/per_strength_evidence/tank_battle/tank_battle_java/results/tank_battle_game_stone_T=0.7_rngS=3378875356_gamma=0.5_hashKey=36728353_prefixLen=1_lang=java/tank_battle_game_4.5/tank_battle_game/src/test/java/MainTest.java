import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
        arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
        assertTrue(arena.getTank(1).isAlive(), "Tank 1 should be alive initially");
        assertTrue(arena.getTank(2).isAlive(), "Tank 2 should be alive initially");
        assertTrue(arena.getTanks().size() == 2, "Two tanks should be present in the arena");
        assertTrue(arena.getWinnerId() == -1, "Winner should be undetermined initially");
        assertTrue(arena.getProjectiles().size() == 0, "No initial projectiles");
        assertTrue(arena.getTank(1).getHealth() == 2, "Initial health of Tank 1 should be 2");
        assertTrue(arena.getTank(2).getHealth() == 2, "Initial health of Tank 2 should be 2");
        assertTrue(arena.getTank(1).getX() == 1, "Initial x coordinate of Tank 1 should be 1");
        assertTrue(arena.getTank(2).getX() == 5, "Initial x coordinate of Tank 2 should be 5");
        assertTrue(arena.getTank(1).getY() == 1, "Initial y coordinate of Tank 1 should be 1");
        assertTrue(arena.getTank(2).getY() == 1, "Initial y coordinate of Tank 2 should be 1");
        assertTrue(arena.getTank(1).getDirection() == Main.Direction.EAST, "Initial direction of Tank 1 should be EAST");
        assertTrue(arena.getTank(2).getDirection() == Main.Direction.WEST, "Initial direction of Tank 2 should be WEST");
        assertTrue(arena.getWinnerId() == -1, "Winner should be undetermined initially");
        assertTrue(arena.getObstacle(1, 2), "Should have an obstacle at (1,2)");
        assertTrue(arena.getObstacle(3, 3), "Should have an obstacle at (3,3)");
        assertTrue(arena.getObstacle(0, 5), "Should have an obstacle at (0,5)");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 into the obstacle at (1,2)

        int x = arena.getTank(1).getX();
        int y = arena.getTank(1).getY();

        assertEquals(1, x, "X coordinate of Tank 1 should remain 1 after attempting to move into obstacle");
        assertEquals(1, y, "Y coordinate of Tank 1 should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        arena.fire(1); // Shoot from Tank 1
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) and hit Tank 2

        assertTrue(arena.getTank(2).getHealth() == 1, "Health of Tank 2 should be reduced to 1 after hit");
        assertTrue(arena.getProjectiles().size() == 0, "Projectile list should be empty after hit");

        arena.fire(1); // Shoot from Tank 1 again
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) and hit Tank 2

        assertTrue(arena.getTank(2).getHealth() == 0, "Health of Tank 2 should be reduced to 0 after hit");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be dead");
        assertTrue(arena.getWinnerId() == 1, "Winner should be Tank 1 after destroying Tank 2");
        assertTrue(arena.getProjectiles().size() == 0, "Projectile list should be empty after hit");
        assertTrue(arena.getTanks().size() == 1, "One tank should remain alive in the arena");
        assertTrue(arena.getTanks().get(0).getId() == 1, "Remaining tank should be Tank 1");
        assertTrue(arena.getTanks().get(0).getHealth() == 2, "Health of remaining tank should be 2");
        assertTrue(arena.getTanks().get(0).getX() == 1, "X coordinate of remaining tank should be 1");
        assertTrue(arena.getTanks().get(0).getY() == 1, "Y coordinate of remaining tank should be 1");
        assertTrue(arena.getTanks().get(0).getDirection() == Main.Direction.EAST, "Direction of remaining tank should be EAST");
        assertTrue(arena.getTanks().get(0).isAlive(), "Remaining tank should be alive");

    }

    private static class MainEntry {
        public MainEntry() {
            Main.main(new String[]{});
        }
    }
}