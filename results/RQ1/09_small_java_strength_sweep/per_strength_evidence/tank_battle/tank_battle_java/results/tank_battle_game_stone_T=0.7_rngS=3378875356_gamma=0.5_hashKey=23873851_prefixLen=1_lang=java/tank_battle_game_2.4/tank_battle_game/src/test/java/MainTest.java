import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Validate default state.
        assertEquals(-1, arena.getWinnerId(), "WinnerId should be -1 after reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks after reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with reset default fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH.
        arena.turnRight(1);

        // Attempt to move Tank 1 into obstacle at (1,2).
        arena.moveForward(1);

        // Validate that Tank 1's position remains unchanged.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should be 1 after attempted invalid move");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should be 1 after attempted invalid move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire a projectile from Tank 1.
        arena.fire(1);
        // Advance the tick three times.
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate that Tank 2 has taken 1 damage and the projectile has been removed.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after the first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles after the first hit");

        // Second attack: Fire a projectile from Tank 1 again.
        arena.fire(1);
        // Advance the tick three times.
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate that Tank 2 has taken a second damage and has been destroyed, setting the winner.
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit");
        assertEquals(1, arena.getWinnerId(), "WinnerId should be 1 after destroying Tank 2");
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the second hit");
    }
}