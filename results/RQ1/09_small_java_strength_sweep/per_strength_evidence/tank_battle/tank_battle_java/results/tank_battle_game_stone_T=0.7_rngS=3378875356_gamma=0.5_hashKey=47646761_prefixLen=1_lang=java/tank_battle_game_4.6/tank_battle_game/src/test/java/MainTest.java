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
        assertEquals(2, tanks.size(), "Reset should initialize exactly 2 tanks");

        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() == 2, "Each tank should have health 2");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create fresh arena and reset to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Find Tank 1 and turn right (EAST to SOUTH)
        arena.turnRight(1);

        // Move forward - expected to block on obstacle at (1,2)
        arena.moveForward(1);

        // Verify that Tank 1's position is unchanged
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX());
        assertEquals(1, tank.getY());

        assertEquals(Main.Direction.SOUTH, tank.getDirection());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create fresh arena and reset to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire projectile from Tank 1 to hit Tank 2
        arena.fire(1);

        // Advance time to resolve the shot
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2 takes damage
        Main.Tank targetTank = arena.getTank(2);
        assertEquals(1, targetTank.getHealth());

        // Fire again to destroy Tank 2
        arena.fire(1);

        arena.tick();
        arena.tick();
        arena.tick();

        List<Main.Projectile> remainingProjectiles = arena.getProjectiles();

        assertEquals(0, remainingProjectiles.size(), "Projectiles list should be empty after all impacts");
        assertEquals(0, arena.getTank(2).getHealth());
        assertFalse(targetTank.isAlive(), "Tank 2 is destroyed and shouldn't be alive");

        assertEquals(arena.getTank(1).getId(), arena.getWinnerId(), "Tank 1 should be the winner after defeating Tank 2");
    }
}