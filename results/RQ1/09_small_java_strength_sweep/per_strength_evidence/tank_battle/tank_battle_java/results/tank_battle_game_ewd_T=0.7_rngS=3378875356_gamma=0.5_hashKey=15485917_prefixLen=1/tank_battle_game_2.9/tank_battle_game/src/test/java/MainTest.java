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
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1);  // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move forward into (1,2) obstacle
        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected
        assertEquals(1, x, "Tank 1 x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Calls
        Main.Tank tank2 = arena.getTank(2);
        int health = tank2.getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(1, health, "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, projectiles.size(), "No projectiles should remain after hitting Tank 2");

        // Second attack: Tank 1 fires again and destroys Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Calls
        boolean isAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        // Expected
        assertFalse(isAlive, "Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Winner id should be 1");
        assertEquals(0, projectiles.size(), "No projectiles should remain after destroying Tank 2");
    }
}