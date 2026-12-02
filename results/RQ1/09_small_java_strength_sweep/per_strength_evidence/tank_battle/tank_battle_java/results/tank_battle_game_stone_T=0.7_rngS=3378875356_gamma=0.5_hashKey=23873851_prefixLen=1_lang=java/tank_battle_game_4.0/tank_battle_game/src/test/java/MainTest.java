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

        // Attempt to move forward, which should be blocked by the obstacle at (1,2).
        arena.moveForward(1); // A07

        // Fetch Tank 1 and validate its position.
        Main.Tank tank1 = arena.getTank(1); // A11

        // Expect position to remain unchanged at (1,1).
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture.
        arena.reset(); // A03

        // First attack: Fire a projectile from Tank 1 and advance ticks.
        arena.fire(1); // A08
        arena.tick();  // A09
        arena.tick();
        arena.tick();

        // Fetch Tank 2 and validate its health.
        Main.Tank tank2 = arena.getTank(2); // A11

        // Expect Tank 2 health to be reduced to 1.
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");

        // Verify no remaining projectiles.
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after collision");

        // Second attack: Fire a projectile from Tank 1 and advance ticks.
        arena.fire(1); // A08
        arena.tick();  // A09
        arena.tick();
        arena.tick();

        // Validate final state of Tank 2.
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after second hit"); // A21

        // Verify Tank 2 is destroyed and Tank 1 is declared the winner.
        int winnerId = arena.getWinnerId(); // A13
        assertEquals(1, winnerId, "Winner should be Tank 1");

        // Verify no remaining projectiles.
        projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after collision");
    }
}