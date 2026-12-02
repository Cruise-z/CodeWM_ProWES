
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

        // Verify that no projectile is fired or added in this scenario
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire projectile from tank 1 and advance it until it hits tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after hitting tank 2");

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");

        // Fire another projectile to destroy tank 2 and determine the winner
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, tank2.isAlive(), "Tank 2 should be destroyed after taking second hit");

        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner id should be 1 (Tank 1)");

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after tank 2 is destroyed");
    }
}