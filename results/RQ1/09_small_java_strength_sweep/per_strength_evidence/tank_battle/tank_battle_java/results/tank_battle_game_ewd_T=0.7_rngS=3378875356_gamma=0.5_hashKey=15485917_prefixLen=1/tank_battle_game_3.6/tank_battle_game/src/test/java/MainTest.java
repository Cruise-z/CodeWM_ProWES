import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected
        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertEquals(2, tanks.size(), "Arena should have 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected
        assertEquals(1, x, "X coordinate should remain 1");
        assertEquals(1, y, "Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: fire from tank 1, then advance projectile 3 times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Check first attack result
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 after first hit should be 1");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after hitting");

        // Second attack: fire from tank 1, then advance projectile 3 times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        // Check second attack result and overall state
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Winner id should be 1");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after hitting");
    }
}