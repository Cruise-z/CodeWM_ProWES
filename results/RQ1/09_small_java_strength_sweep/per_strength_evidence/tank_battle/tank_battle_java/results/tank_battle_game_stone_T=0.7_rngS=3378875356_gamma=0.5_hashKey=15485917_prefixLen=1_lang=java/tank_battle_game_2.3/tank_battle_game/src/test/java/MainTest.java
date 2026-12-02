import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls:
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected:
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "Default fixture should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup:
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        arena.turnRight(1); // Tank 1 faces SOUTH
        arena.moveForward(1); // Attempt to move into obstacle at (1,2)
        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected:
        assertEquals(1, x, "X coordinate should remain 1");
        assertEquals(1, y, "Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup:
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack:
        arena.fire(1); // Fire from Tank 1
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Move projectile towards Tank 2
        }
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        // Expected:
        assertEquals(1, healthAfterFirstHit, "Health of Tank 2 after first hit should be 1");
        assertTrue(projectilesAfterFirstHit.isEmpty(), "Projectiles should be removed after hitting Tank 2");

        // Second attack:
        arena.fire(1); // Fire from Tank 1 again
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Move projectile towards Tank 2
        }
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // Expected:
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed after second hit");
        assertEquals(1, winnerId, "Winner should be Tank 1");
        assertTrue(projectilesAfterSecondHit.isEmpty(), "Projectiles should be removed after hitting Tank 2");
    }
}