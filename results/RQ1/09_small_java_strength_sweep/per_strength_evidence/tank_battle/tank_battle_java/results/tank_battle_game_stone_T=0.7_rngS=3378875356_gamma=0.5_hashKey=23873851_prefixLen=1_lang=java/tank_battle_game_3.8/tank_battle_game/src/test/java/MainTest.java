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

        // Reset to default fixture.
        arena.reset(); // A03

        // Rotate Tank 1 from EAST to SOUTH.
        arena.turnRight(1); // A06

        // Attempt to move forward into obstacle at (1,2).
        arena.moveForward(1); // A07

        // Verify Tank 1's position is unchanged.
        Main.Tank tank1 = arena.getTank(1); // A11
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture.
        arena.reset(); // A03

        // Tank 1 fires at Tank 2.
        arena.fire(1); // A08

        // Advance projectile towards Tank 2.
        arena.tick(); // A09
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken 1 damage and projectile is removed.
        Main.Tank tank2 = arena.getTank(2); // A11
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after one hit");
        assertEquals(0, projectiles.size(), "Projectiles should be empty after collision");

        // Tank 1 fires again at Tank 2.
        arena.fire(1); // A08

        // Advance projectile towards Tank 2.
        arena.tick(); // A09
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken final damage, destroyed, and Tank 1 is winner.
        tank2 = arena.getTank(2); // A11
        boolean isAlive = tank2.isAlive(); // A21
        int winnerId = arena.getWinnerId(); // A13
        projectiles = arena.getProjectiles(); // A12
        assertFalse(isAlive, "Tank 2 should be destroyed after second hit");
        assertEquals(1, winnerId, "WinnerId should be 1 as only one tank remains");
        assertEquals(0, projectiles.size(), "Projectiles should be empty after collision");
    }
}