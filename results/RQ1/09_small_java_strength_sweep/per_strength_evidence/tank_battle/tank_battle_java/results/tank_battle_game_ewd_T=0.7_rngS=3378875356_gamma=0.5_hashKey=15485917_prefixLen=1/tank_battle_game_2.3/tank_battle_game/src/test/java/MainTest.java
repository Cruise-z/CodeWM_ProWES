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
        arena.moveForward(1);  // Tank 1 attempts to move forward into (1,2)
        Main.Tank tank = arena.getTank(1);
        int finalX = tank.getX();
        int finalY = tank.getY();

        // Expected
        assertEquals(1, finalX, "Tank 1 should not move horizontally.");
        assertEquals(1, finalY, "Tank 1 should not move vertically.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2 health after first hit
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstAttack = arena.getProjectiles();

        // Expected after first hit
        assertEquals(1, healthAfterFirstHit, "Tank 2 health should be reduced to 1.");
        assertTrue(projectilesAfterFirstAttack.isEmpty(), "Projectile should be removed after hitting Tank 2.");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2 status after second hit
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondAttack = arena.getProjectiles();

        // Expected after second hit
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed.");
        assertEquals(1, winnerId, "Tank 1 should be the winner.");
        assertTrue(projectilesAfterSecondAttack.isEmpty(), "No projectiles should remain after both hits.");
    }
}