import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct the Arena through Main.main
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Check winnerId
        int winnerId = arena.getWinnerId();
        assertEquals(-1, winnerId, "Initial winnerId should be -1");

        // Check number of tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture
        arena.reset();

        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should be facing SOUTH after turning right");

        // Attempt to move forward, which should be blocked by an obstacle at (1,2)
        arena.moveForward(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Check position remained unchanged
        assertEquals(1, x, "Tank 1's x-coordinate after attempted movement should remain 1");
        assertEquals(1, y, "Tank 1's y-coordinate after attempted movement should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture
        arena.reset();

        // Tank 1 fires at Tank 2
        arena.fire(1);
        // Advance projectiles three ticks (projectiles should hit Tank 2)
        arena.tick();
        arena.tick();
        arena.tick();

        // Check state after the first hit
        Main.Tank tank2 = arena.getTank(2);
        int healthTank2 = tank2.getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();
        int projectileSize = projectiles.size();

        // Verify health and no remaining projectiles
        assertEquals(1, healthTank2, "Tank 2's health should be reduced to 1 after the first hit");
        assertEquals(0, projectileSize, "Projectiles should be removed after collision with Tank 2");

        // Tank 1 fires again at Tank 2
        arena.fire(1);
        // Advance projectiles three ticks (projectiles should hit Tank 2 again)
        arena.tick();
        arena.tick();
        arena.tick();

        // Check state after the second hit
        boolean isAliveTank2 = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectileSize = projectiles.size();

        // Verify Tank 2 destruction, set winner, and no remaining projectiles
        assertFalse(isAliveTank2, "Tank 2 should be destroyed after the second hit");
        assertEquals(1, winnerId, "WinnerId should be 1 after defeating Tank 2");
        assertEquals(0, projectileSize, "Projectiles should be removed after collision with Tank 2");
    }
}