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
        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1); // Tank 1 turns south
        arena.moveForward(1); // Tank 1 attempts to move forward into obstacle

        Main.Tank tank1 = arena.getTank(1);
        int finalX = tank1.getX();
        int finalY = tank1.getY();

        // Expected
        assertEquals(1, finalX, "Tank 1 should not have moved horizontally");
        assertEquals(1, finalY, "Tank 1 should not have moved vertically");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        assertTrue(projectiles.isEmpty(), "Projectiles should be removed after hitting a tank");

        // Second attack: Tank 1 fires and kills Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        int winnerId = arena.getWinnerId();
        boolean tank2IsAlive = tank2.isAlive();
        projectiles = arena.getProjectiles();

        // Expected
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed after the second hit");
        assertEquals(1, winnerId, "Tank 1 should be the winner");
        assertTrue(projectiles.isEmpty(), "Projectiles should be removed after hitting a tank");
    }
}