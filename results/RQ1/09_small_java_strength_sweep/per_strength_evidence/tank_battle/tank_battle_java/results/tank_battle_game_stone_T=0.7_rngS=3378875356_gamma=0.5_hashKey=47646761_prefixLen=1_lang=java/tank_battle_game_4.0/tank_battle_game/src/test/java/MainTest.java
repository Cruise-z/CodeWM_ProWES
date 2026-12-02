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

        arena.turnRight(1);  // Tank 1 now facing SOUTH
        arena.moveForward(1);  // Move forward towards the obstacle at (1,2)

        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate after move should be 1");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate after move should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        arena.fire(1);  // Tank 1 fires a projectile towards Tank 2
        arena.tick();  // Advance projectile to (2, 1)
        arena.tick();  // Advance projectile to (3, 1)
        arena.tick();  // Advance projectile to (4, 1)
        arena.tick();  // Advance projectile to (5, 1), hit Tank 2

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after hitting tank 2");

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1");

        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();  // Advance projectile to (2, 1)
        arena.tick();  // Advance projectile to (3, 1)
        arena.tick();  // Advance projectile to (4, 1)
        arena.tick();  // Advance projectile to (5, 1), hit Tank 2 again

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should still be empty");

        tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth(), "Tank 2's health should be reduced to 0");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 with id 1");
    }
}