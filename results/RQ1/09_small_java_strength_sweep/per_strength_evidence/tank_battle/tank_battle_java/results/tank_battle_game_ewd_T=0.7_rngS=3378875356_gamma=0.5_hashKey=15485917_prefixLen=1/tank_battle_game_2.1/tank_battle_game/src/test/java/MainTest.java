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
        assertEquals(-1, winnerId, "Default winner id should be -1");
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1);  // Tank 1 turns south
        arena.moveForward(1);  // Tank 1 attempts to move forward into obstacle (1,2)
        Main.Tank tank1 = arena.getTank(1);
        int newX = tank1.getX();
        int newY = tank1.getY();

        // Expected
        assertEquals(1, newX, "X coordinate should remain 1");
        assertEquals(1, newY, "Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack
        arena.fire(1);  // Tank 1 fires a projectile towards Tank 2
        arena.tick();   // Move projectile to (2,1)
        arena.tick();   // Move projectile to (3,1)
        arena.tick();   // Move projectile to (4,1)

        // Observe
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");
        assertEquals(0, projectiles.size(), "Projectile list should be empty");

        // Second attack
        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();   // Move projectile to (2,1)
        arena.tick();   // Move projectile to (3,1)
        arena.tick();   // Move projectile to (4,1)
        arena.tick();   // Move projectile to (5,1), hitting Tank 2

        // Observe
        boolean tank2Alive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        // Expected
        assertFalse(tank2Alive, "Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Winner id should be 1");
        assertEquals(0, projectiles.size(), "Projectile list should be empty");
    }
}