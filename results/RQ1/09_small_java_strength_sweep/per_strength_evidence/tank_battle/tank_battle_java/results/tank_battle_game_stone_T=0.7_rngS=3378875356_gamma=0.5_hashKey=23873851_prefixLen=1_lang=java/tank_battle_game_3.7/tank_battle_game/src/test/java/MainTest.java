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
        int winnerId = arena.getWinnerId(); // A13
        List<Main.Tank> tanks = arena.getTanks(); // A10

        // Expect no side effects and correct initial state.
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset(); // A03

        // Rotate Tank 1 from EAST to SOUTH.
        arena.turnRight(1); // A06

        // Attempt to move Tank 1 into an obstacle at (1,2).
        arena.moveForward(1); // A07

        // Verify Tank 1's position is unchanged.
        Main.Tank tank1 = arena.getTank(1); // A11
        int x = tank1.getX(); // A17
        int y = tank1.getY(); // A18

        // Expect position to remain (1,1).
        assertEquals(1, x, "Tank 1's x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset(); // A03

        // First attack: Fire a projectile from Tank 1.
        arena.fire(1); // A08
        // Advance the tick 3 times.
        arena.tick(); // A09
        arena.tick();
        arena.tick();

        // Verify Tank 2's health and projectiles list.
        Main.Tank tank2 = arena.getTank(2); // A11
        int healthAfterFirstHit = tank2.getHealth(); // A20
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12

        // Expect Tank 2's health to be reduced to 1 and no remaining projectiles.
        assertEquals(1, healthAfterFirstHit, "Tank 2's health should be 1 after the first hit");
        assertTrue(projectiles.isEmpty(), "There should be no remaining projectiles after the tick sequence");

        // Second attack: Fire a projectile from Tank 1.
        arena.fire(1);
        // Advance the tick 3 times.
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's state and winner.
        boolean isAliveAfterSecondHit = tank2.isAlive(); // A21
        int winnerId = arena.getWinnerId(); // A13
        int remainingProjectilesSize = arena.getProjectiles().size(); // A12

        // Expect Tank 2 to not be alive and Tank 1 to be the winner.
        assertFalse(isAliveAfterSecondHit, "Tank 2 should be destroyed after the second hit");
        assertEquals(1, winnerId, "WinnerId should be 1 after destroying Tank 2");
        assertEquals(0, remainingProjectilesSize, "There should be no remaining projectiles after the tank's death");
    }
}