import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method
        Main.main(new String[]{});

        // Construct a fresh Arena
        Main.Arena arena = new Main.Arena();

        // Verify initial state
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks initially");

        // Check tank details
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 X should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 X should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 Y should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should block at the obstacle
        arena.moveForward(1);

        // Verify position remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "Tank 1 X should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the tick three times to move the projectile into Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 health is reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain");

        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the tick three times to move the projectile into Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed and Tank 1 is the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain");
    }

    private void assertNotNull(Main.Tank tank, String message) {
        if (tank == null) {
            throw new AssertionError(message);
        }
    }
}