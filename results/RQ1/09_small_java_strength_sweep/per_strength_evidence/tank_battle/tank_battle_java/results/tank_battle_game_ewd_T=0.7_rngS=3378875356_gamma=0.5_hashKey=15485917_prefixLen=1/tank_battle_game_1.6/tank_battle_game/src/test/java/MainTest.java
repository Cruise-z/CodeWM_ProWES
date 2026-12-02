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
        assertEquals(2, tanks.size(), "Arena should have 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1); // Tank 1 turns to face SOUTH
        arena.moveForward(1); // Tank 1 attempts to move forward into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Expected
        assertEquals(1, x, "Tank 1 x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile 1 step (2,1)
        arena.tick(); // Move projectile 2 steps (3,1)
        arena.tick(); // Move projectile 3 steps (4,1)

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected after first hit
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, projectiles.size(), "No projectiles should remain after hitting Tank 2");

        // Second attack: Tank 1 fires again at Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile 1 step (2,1)
        arena.tick(); // Move projectile 2 steps (3,1)
        arena.tick(); // Move projectile 3 steps (4,1)

        // Calls to check the state after the second hit
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        // Expected after second hit
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed after second hit");
        assertEquals(1, winnerId, "Winner id should be 1 after Tank 2 is destroyed");
        assertEquals(0, projectiles.size(), "No projectiles should remain after hitting Tank 2");
    }
}