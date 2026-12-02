
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tank list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() == 2, "Each tank should have health 2 at reset");
            assertTrue(tank.isAlive(), "Each tank should be alive at reset");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn tank 1 to face SOUTH and try moving forward into an obstacle
        arena.turnRight(1);
        arena.moveForward(1);

        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should remain at 1");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should remain at 1");

        // Verify the other properties
        assertEquals(Main.Direction.SOUTH, tank.getDirection(), "Tank 1 direction should be SOUTH");
        assertEquals(2, tank.getHealth(), "Tank 1 health should remain at 2");
        assertTrue(tank.isAlive(), "Tank 1 should be alive");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: fire from Tank 1 to hit Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank targetTank = arena.getTank(2);
        assertEquals(1, targetTank.getHealth(), "Tank 2 health should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after hitting tank");

        // Second attack: fire again to destroy Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, targetTank.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1");

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty at the end");
    }
}