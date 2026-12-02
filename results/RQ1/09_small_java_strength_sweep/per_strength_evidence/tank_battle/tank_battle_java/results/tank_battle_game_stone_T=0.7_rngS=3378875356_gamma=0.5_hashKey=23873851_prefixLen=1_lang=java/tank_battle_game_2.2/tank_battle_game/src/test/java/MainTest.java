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
        
        // Validate default deterministic state (winnerId == -1, two tanks).
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks initially");

        // Check tank positions and directions.
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);
        assertEquals(1, tank1.getId(), "First tank should have id 1");
        assertEquals(1, tank1.getX(), "First tank should be at x=1");
        assertEquals(1, tank1.getY(), "First tank should be at y=1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "First tank should be facing EAST");

        assertEquals(2, tank2.getId(), "Second tank should have id 2");
        assertEquals(5, tank2.getX(), "Second tank should be at x=5");
        assertEquals(1, tank2.getY(), "Second tank should be at y=1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Second tank should be facing WEST");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure initial state.
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH.
        arena.turnRight(1);

        // Attempt to move Tank 1 into the obstacle at (1,2).
        arena.moveForward(1);

        // Verify Tank 1's position is unchanged.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure initial state.
        arena.reset();

        // First attack: Fire a projectile from Tank 1 towards Tank 2.
        arena.fire(1);
        // Advance the tick three times to move the projectile towards Tank 2.
        arena.tick();
        arena.tick();
        arena.tick();

        // Check state after the first hit.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have health 1 after the first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after the first hit");

        // Second attack: Fire a projectile again from Tank 1 towards Tank 2.
        arena.fire(1);
        // Advance the tick three times to move the projectile towards Tank 2.
        arena.tick();
        arena.tick();
        arena.tick();

        // Check state after the second hit.
        assertEquals(0, tank2.getHealth(), "Tank 2 should have health 0 after the second hit");
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit");
        assertEquals(1, arena.getWinnerId(), "Player 1 should be the winner after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after the second hit");
    }
}