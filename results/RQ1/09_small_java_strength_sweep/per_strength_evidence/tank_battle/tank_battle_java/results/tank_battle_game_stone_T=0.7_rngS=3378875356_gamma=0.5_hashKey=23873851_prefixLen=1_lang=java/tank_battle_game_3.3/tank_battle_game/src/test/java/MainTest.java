import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Validate default state.
        assertEquals(-1, arena.getWinnerId(), "Winner Id should be -1 after initialization");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks after initialization");

        // Validate tank details.
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);
        assertEquals(1, tank1.getId(), "First tank should have id 1");
        assertEquals(5, tank2.getId(), "Second tank should have id 2");
        assertEquals(2, tank1.getHealth(), "First tank should have health 2");
        assertEquals(2, tank2.getHealth(), "Second tank should have health 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture.
        arena.reset();

        // Rotate tank 1 from EAST to SOUTH.
        arena.turnRight(1);
        // Attempt to move forward, which should be blocked by the obstacle at (1,2).
        arena.moveForward(1);

        // Validate tank position remains unchanged.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture.
        arena.reset();

        // Fire a projectile from Tank 1 and advance ticks to hit Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate state after the first hit.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have health 1 after the first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the first hit");

        // Fire a second projectile and advance ticks to hit Tank 2 again.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate state after the second hit.
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit");
        assertEquals(1, arena.getWinnerId(), "Winner Id should be 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the second hit");
    }
}