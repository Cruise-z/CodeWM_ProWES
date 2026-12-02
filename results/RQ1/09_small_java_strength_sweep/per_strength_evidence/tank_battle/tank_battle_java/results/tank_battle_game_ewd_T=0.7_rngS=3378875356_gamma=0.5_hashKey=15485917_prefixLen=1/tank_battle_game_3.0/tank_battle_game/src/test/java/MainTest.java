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
        arena.turnRight(1);  // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move forward into (1, 2)
        Main.Tank tank = arena.getTank(1);
        int newX = tank.getX();
        int newY = tank.getY();

        // Expected
        assertEquals(1, newX, "Tank 1 should not move, x should be 1");
        assertEquals(1, newY, "Tank 1 should not move, y should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and projectile hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected after first hit
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");
        assertTrue(projectiles.isEmpty(), "No projectiles should be in the arena");

        // Second attack: Tank 1 fires again and projectile hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> remainingProjectiles = arena.getProjectiles();

        // Expected after second hit
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Winner id should be 1");
        assertTrue(remainingProjectiles.isEmpty(), "No projectiles should be in the arena");
    }
}