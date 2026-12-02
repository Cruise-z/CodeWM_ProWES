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
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test moving a tank into an obstacle
        Main.Arena arena = new Main.Arena();
        arena.reset();

        arena.turnRight(1);  // Tank 1 now facing SOUTH
        arena.moveForward(1); // Attempt to move into obstacle at (1,2)

        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Tank 1 should not be null");
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should be unchanged");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile hitting tank and determining a winner
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank targetTank = arena.getTank(2);
        assertNotNull(targetTank, "Tank 2 should not be null");
        assertEquals(1, targetTank.getHealth(), "Tank 2 health should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Second attack from Tank 1 to destroy Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, targetTank.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 (Tank 1)");

        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after second hit");
    }
}