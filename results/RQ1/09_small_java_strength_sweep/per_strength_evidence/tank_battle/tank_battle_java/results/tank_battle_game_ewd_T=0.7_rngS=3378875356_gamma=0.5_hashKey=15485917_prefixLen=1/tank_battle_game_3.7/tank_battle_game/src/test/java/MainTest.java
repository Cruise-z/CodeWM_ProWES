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
        int finalX = tank.getX();
        int finalY = tank.getY();

        // Expected
        assertEquals(1, finalX, "X position should be 1 after attempted movement into obstacle");
        assertEquals(1, finalY, "Y position should be 1 after attempted movement into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: fire from tank 1, move projectiles, check tank 2 health
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        int firstHitHealth = tank2.getHealth();

        // Expected
        assertEquals(1, firstHitHealth, "Tank 2 health after first hit should be 1");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after hitting tank 2");

        // Second attack: fire from tank 1, move projectiles, check tank 2 is dead and tank 1 wins
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> remainingProjectiles = arena.getProjectiles();

        // Expected
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed after second hit");
        assertEquals(1, winnerId, "Tank 1 should be the winner after destroying tank 2");
        assertEquals(0, remainingProjectiles.size(), "No projectiles should be remaining in the arena");
    }
}