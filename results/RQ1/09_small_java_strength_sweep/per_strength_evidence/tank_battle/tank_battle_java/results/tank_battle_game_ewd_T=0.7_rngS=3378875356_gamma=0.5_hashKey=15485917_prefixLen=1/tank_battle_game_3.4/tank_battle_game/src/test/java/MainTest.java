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
        arena.turnRight(1);  // Tank 1 turns south
        arena.moveForward(1);  // Tank 1 attempts to move forward into (1,2) which is an obstacle
        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected
        assertEquals(1, x, "Tank 1 should stay at x-coordinate 1");
        assertEquals(1, y, "Tank 1 should stay at y-coordinate 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires a projectile that hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2 health should be 1");
        assertEquals(0, projectiles.size(), "Projectile should be removed after hitting the tank");

        // Second attack: Tank 1 fires another projectile that hits Tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        // Expected
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed after the second hit");
        assertEquals(1, winnerId, "Tank 1 should be the winner");
        assertEquals(0, projectiles.size(), "Projectile should be removed after hitting the tank");
    }
}