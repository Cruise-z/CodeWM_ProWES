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
            fail("Main.main should not throw any exceptions", e);
        }

        // Construct a fresh Arena and validate its initial deterministic state
        Main.Arena arena = new Main.Arena();

        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() == 2, "Each tank should have health 2");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create and reset arena to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Move tank 1 to face south
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 direction should be SOUTH");

        // Move tank 1 forward, attempting to go into obstacle at (1,2)
        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should be 1");

        // Verify that position is unchanged
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should still be 1");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should still be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create and reset arena to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire projectile from tank 1 to hit tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2 health should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Fire another projectile to destroy tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        assertEquals(false, arena.getTank(2).isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 (Tank 1)");
    }
}