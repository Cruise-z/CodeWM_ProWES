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
        arena.reset(); // Ensure a fresh state

        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
        assertTrue(tanks.stream().allMatch(Main.Tank::isAlive), "Both tanks should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();

        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Try to move Tank 1 into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");

        int x = tank1.getX();
        int y = tank1.getY();

        assertEquals(1, x, "X coordinate of Tank 1 should remain 1 after blocked movement");
        assertEquals(1, y, "Y coordinate of Tank 1 should remain 1 after blocked movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        arena.fire(1); // Shoot from Tank 1
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) hitting Tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");

        int healthAfterFirstHit = tank2.getHealth();
        boolean isAliveAfterFirstHit = tank2.isAlive();

        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();
        int winnerIdAfterFirstHit = arena.getWinnerId();

        assertEquals(1, healthAfterFirstHit, "Health of Tank 2 should be 1 after the first hit");
        assertTrue(isAliveAfterFirstHit, "Tank 2 should be alive after the first hit");
        assertTrue(projectilesAfterFirstHit.isEmpty(), "All projectiles should be removed after the first hit");
        assertEquals(-1, winnerIdAfterFirstHit, "Winner should be undecided after the first hit");

        arena.fire(1); // Shoot again from Tank 1
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) hitting and destroying Tank 2

        int healthAfterSecondHit = tank2.getHealth();
        boolean isAliveAfterSecondHit = tank2.isAlive();

        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();
        int winnerIdAfterSecondHit = arena.getWinnerId();

        assertEquals(0, healthAfterSecondHit, "Health of Tank 2 should be 0 after the second hit");
        assertFalse(isAliveAfterSecondHit, "Tank 2 should be dead after the second hit");
        assertTrue(projectilesAfterSecondHit.isEmpty(), "All projectiles should be removed after the second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Winner should be Tank 1 after destroying Tank 2");
    }

    private static class MainEntry {
        public static void main(String[] args) {
            // Simulate Main.main method
            new Main.Arena();
        }
    }
}