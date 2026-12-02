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
        arena.reset(); // Ensure a fresh state

        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();

        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        assertEquals(1, x, "X coordinate of Tank 1 should remain 1 after blocked movement");
        assertEquals(1, y, "Y coordinate of Tank 1 should remain 1 after blocked movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        arena.fire(1); // Fire from Tank 1
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)

        arena.tick(); // Move projectile to (5,1), hits Tank 2, reducing its health to 1
        List<Main.Projectile> projectiles = arena.getProjectiles();
        int healthTank2 = arena.getTank(2).getHealth();
        assertFalse(projectiles.isEmpty(), "One projectile should remain after hit");

        arena.tick(); // Move remaining projectile to (5,1), hits Tank 2 again, reducing its health to 0
        arena.tick(); // Remove destroyed projectile
        projectiles = arena.getProjectiles();
        boolean isTank2Alive = arena.getTank(2).isAlive();
        int winnerId = arena.getWinnerId();

        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
        assertFalse(isTank2Alive, "Tank 2 should be dead");
        assertEquals(1, winnerId, "Winner should be Tank 1 after destroying Tank 2");
    }

    private static class MainEntry {
        public MainEntry() {
            Main.main(new String[]{});
        }
    }
}