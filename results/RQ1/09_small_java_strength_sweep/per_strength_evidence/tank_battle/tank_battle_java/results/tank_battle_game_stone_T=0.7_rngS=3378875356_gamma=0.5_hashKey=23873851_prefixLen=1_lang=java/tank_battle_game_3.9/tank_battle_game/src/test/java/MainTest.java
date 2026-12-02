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
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate after attempted move should be 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate after attempted move should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture.
        arena.reset(); // A03

        // Attack Tank 2 twice with Tank 1.
        arena.fire(1); // A08
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's health and that projectile is removed.
        Main.Tank tank2 = arena.getTank(2); // A11
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12

        // After first hit.
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after collision");

        // Second attack.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // After second hit.
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        int winnerId = arena.getWinnerId(); // A13
        assertEquals(1, winnerId, "Winner should be Tank 1 after defeating Tank 2");
    }
}