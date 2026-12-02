import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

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
        assertEquals(-1, winnerId, "Default winner id should be -1.");
        assertNotNull(tanks, "Tanks list should not be null.");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1);  // Tank 1 turns SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move forward into obstacle (1,2)
        Main.Tank tank = arena.getTank(1);
        int newX = tank.getX();
        int newY = tank.getY();

        // Expected
        assertEquals(1, newX, "Tank 1 x-coordinate should remain 1.");
        assertEquals(1, newY, "Tank 1 y-coordinate should remain 1.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack
        arena.fire(1);  // Tank 1 fires projectile towards Tank 2
        arena.tick();  // Move projectile forward
        arena.tick();  // Move projectile forward
        arena.tick();  // Move projectile forward, hits Tank 2
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected after first hit
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1.");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive.");
        assertEquals(0, projectiles.size(), "No projectiles should remain.");

        // Second attack
        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();  // Move projectile forward
        arena.tick();  // Move projectile forward
        arena.tick();  // Move projectile forward, hits Tank 2 again
        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        int winnerId = arena.getWinnerId();

        // Expected after second hit
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be reduced to 0.");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed.");
        assertEquals(1, winnerId, "Winner id should be 1.");
        assertEquals(0, projectiles.size(), "No projectiles should remain.");
    }
}