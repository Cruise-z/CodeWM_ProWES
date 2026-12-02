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
        assertEquals(2, tanks.size(), "Number of tanks should be 2");

        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() > 0, "Each tank should be alive");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 starts at (1, 1) facing EAST
        arena.turnRight(1);  // Now facing SOUTH
        arena.moveForward(1);  // Try moving forward into obstacle at (1, 2)

        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should be unchanged");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1, 1) facing EAST, Tank 2 at (5, 1) facing WEST
        arena.fire(1);  // Fire projectile towards Tank 2
        arena.tick();  // Move projectile to (2, 1)
        arena.tick();  // Move projectile to (3, 1)
        arena.tick();  // Move projectile to (4, 1)
        arena.tick();  // Move projectile to (5, 1), hit Tank 2

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after hitting Tank 2");

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");

        arena.fire(1);  // Fire another projectile towards Tank 2
        arena.tick();  // Move projectile to (2, 1)
        arena.tick();  // Move projectile to (3, 1)
        arena.tick();  // Move projectile to (4, 1)
        arena.tick();  // Move projectile to (5, 1), hit Tank 2 again

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after hitting Tank 2 again");

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after taking two hits");

        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Tank 1 should be the winner after Tank 2 is destroyed");
    }
}