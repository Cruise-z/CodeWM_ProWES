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
        arena.turnRight(1); // Tank 1 turns to SOUTH
        arena.moveForward(1); // Tank 1 attempts to move forward into (1,2)

        // Get Tank 1's position:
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
        arena.fire(1); // Tank 1 fires a projectile
        arena.tick(); // Move the projectile to (2,1)
        arena.tick(); // Move the projectile to (3,1)
        arena.tick(); // Move the projectile to (4,1)

        // Check Tank 2's health after the first hit:
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        // Expected:
        assertEquals(1, healthAfterFirstHit, "Tank 2's health should be reduced to 1");
        assertEquals(0, projectilesAfterFirstHit.size(), "Projectile should be removed after hitting Tank 2");

        // Second attack:
        arena.fire(1); // Tank 1 fires another projectile
        arena.tick(); // Move the projectile to (2,1)
        arena.tick(); // Move the projectile to (3,1)
        arena.tick(); // Move the projectile to (4,1)
        arena.tick(); // Move the projectile to (5,1)

        // Check Tank 2's state and arena's winner after the second hit:
        boolean tank2IsAliveAfterSecondHit = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // Expected:
        assertFalse(tank2IsAliveAfterSecondHit, "Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Tank 1 should be the winner");
        assertEquals(0, projectilesAfterSecondHit.size(), "Projectile should be removed after hitting Tank 2");
    }
}