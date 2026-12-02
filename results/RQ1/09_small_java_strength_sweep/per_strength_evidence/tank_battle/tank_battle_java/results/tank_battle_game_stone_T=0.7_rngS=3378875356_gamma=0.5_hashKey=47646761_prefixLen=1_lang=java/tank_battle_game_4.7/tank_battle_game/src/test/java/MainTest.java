import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main did not return cleanly: " + e.getMessage());
        }

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Verify default deterministic state
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1");

        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Number of tanks should be 2");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() == 2, "Each tank should have health 2");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create and reset arena
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Move tank 1 to face south
        arena.turnRight(1);

        // Try moving forward when blocked by obstacle
        arena.moveForward(1);

        // Verify that position is unchanged
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate after move attempt");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate after move attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create and reset arena
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack from tank 1 to hit tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 is hit once
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty");

        // Second attack from tank 1 to destroy tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 is destroyed and Tank 1 is the winner
        assertEquals(false, tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1");

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty");
    }
}