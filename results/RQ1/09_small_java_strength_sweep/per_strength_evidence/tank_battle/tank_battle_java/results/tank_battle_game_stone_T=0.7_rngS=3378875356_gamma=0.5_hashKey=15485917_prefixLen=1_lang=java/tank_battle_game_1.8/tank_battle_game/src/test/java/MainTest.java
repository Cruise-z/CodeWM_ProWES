import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it runs without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Validate default state
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have 2 tanks at start");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 starts at (1,1) facing EAST
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Initial X position of Tank 1 should be 1");
        assertEquals(1, tank1.getY(), "Initial Y position of Tank 1 should be 1");

        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into obstacle at (1,2)
        arena.moveForward(1);

        // Verify position unchanged
        assertEquals(1, tank1.getX(), "X position of Tank 1 should remain 1");
        assertEquals(1, tank1.getY(), "Y position of Tank 1 should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(2, tank2.getHealth(), "Initial health of Tank 2 should be 2");

        // First attack: Fire from Tank 1, then advance projectile three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health reduced to 1, and no projectiles remain
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 after first hit should be 1");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after hitting Tank 2");

        // Second attack: Fire from Tank 1, then advance projectile three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed, and Tank 1 is winner
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");

        // Verify no projectiles remain
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after second hit");
    }
}