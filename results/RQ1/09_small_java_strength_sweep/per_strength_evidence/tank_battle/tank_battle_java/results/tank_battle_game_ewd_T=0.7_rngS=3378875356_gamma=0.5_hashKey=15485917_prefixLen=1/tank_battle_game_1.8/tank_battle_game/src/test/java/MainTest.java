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
        assertEquals(2, tanks.size(), "Default fixture should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1); // Tank 1 turns to SOUTH
        arena.moveForward(1); // Attempt to move Tank 1 into (1,2) which is an obstacle
        Main.Tank tank1 = arena.getTank(1);
        int finalX = tank1.getX();
        int finalY = tank1.getY();

        // Expected
        assertEquals(1, finalX, "Tank 1 should not move, x-coordinate should remain 1");
        assertEquals(1, finalY, "Tank 1 should not move, y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected after first hit
        assertEquals(1, tank2.getHealth(), "After one hit, Tank 2's health should be 1");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after hitting a tank");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        int winnerId = arena.getWinnerId();
        boolean tank2IsAlive = tank2.isAlive();
        projectiles = arena.getProjectiles();

        // Expected after second hit
        assertFalse(tank2IsAlive, "After two hits, Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Winner should be Tank 1");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after hitting a tank");
    }
}