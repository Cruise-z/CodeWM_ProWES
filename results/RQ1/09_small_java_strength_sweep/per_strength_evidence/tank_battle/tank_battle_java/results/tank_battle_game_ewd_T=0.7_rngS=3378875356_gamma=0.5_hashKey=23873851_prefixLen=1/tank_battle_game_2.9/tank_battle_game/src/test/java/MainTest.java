import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Verify the default state of the Arena.
        assertEquals(-1, arena.getWinnerId(), "Winner Id should be -1 when no tanks are destroyed");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly two tanks in the default fixture");

        // Verify the positions and health of the tanks.
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank1, "Tank with id 1 should be present in the default fixture");
        assertNotNull(tank2, "Tank with id 2 should be present in the default fixture");

        assertEquals(1, tank1.getId(), "Tank 1 should have id 1");
        assertEquals(1, tank1.getX(), "Tank 1 should be at x-coordinate 1");
        assertEquals(1, tank1.getY(), "Tank 1 should be at y-coordinate 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 should be facing EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 should have health 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive in the default fixture");

        assertEquals(2, tank2.getId(), "Tank 2 should have id 2");
        assertEquals(5, tank2.getX(), "Tank 2 should be at x-coordinate 5");
        assertEquals(1, tank2.getY(), "Tank 2 should be at y-coordinate 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 should be facing WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 should have health 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive in the default fixture");

        // Verify the absence of projectiles in the default fixture.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles in the default fixture");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH (A06).
        arena.turnRight(1);
        arena.turnRight(1);
        arena.turnRight(1);

        // Attempt to move Tank 1 into obstacle at (1,2) (A07).
        arena.moveForward(1);

        // Verify Tank 1's position is unchanged (A11, A17, A18).
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank with id 1 should be present in the default fixture");

        assertEquals(1, tank1.getX(), "Tank 1 should remain at x-coordinate 1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y-coordinate 1");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire a projectile from Tank 1 to hit Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's health and the presence/absence of projectiles after the first hit.
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank with id 2 should be present in the default fixture");

        assertEquals(1, tank2.getHealth(), "Tank 2 should have health reduced to 1 after the first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the first hit");

        // Fire a second projectile from Tank 1 to hit Tank 2 again and destroy it.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's state and the presence/absence of projectiles after the second hit.
        tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank with id 2 should be present in the default fixture");

        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit");
        assertEquals(0, tank2.getHealth(), "Tank 2 should have health reduced to 0 after the second hit");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the second hit");

        // Verify the winner id.
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner Id should be set to Tank 1 after destroying Tank 2");
    }

    private void assertNotNull(Main.Tank tank, String message) {
        if (tank == null) {
            throw new AssertionError(message);
        }
    }

    private void assertNotNull(Main.Projectile projectile, String message) {
        if (projectile == null) {
            throw new AssertionError(message);
        }
    }
}