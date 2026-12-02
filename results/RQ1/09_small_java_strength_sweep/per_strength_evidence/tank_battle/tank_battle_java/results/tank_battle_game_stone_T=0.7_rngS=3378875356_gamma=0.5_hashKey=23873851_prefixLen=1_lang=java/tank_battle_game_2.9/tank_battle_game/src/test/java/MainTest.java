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
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default state.
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH.
        arena.turnRight(1);

        // Attempt to move forward into obstacle at (1,2).
        arena.moveForward(1);

        // Validate that position remains unchanged.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after attempted invalid move");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after attempted invalid move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default state.
        arena.reset();

        // First attack: Fire projectile from Tank 1 towards Tank 2.
        arena.fire(1);
        // Advance projectile until it hits Tank 2.
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate that Tank 2 has taken damage and projectile is removed.
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit");
        assertEquals(0, projectiles.size(), "Projectile should be removed after collision");

        // Second attack: Fire projectile again from Tank 1 towards Tank 2.
        arena.fire(1);
        // Advance projectile until it hits Tank 2.
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate that Tank 2 is destroyed and Tank 1 is declared winner.
        tank2 = arena.getTank(2);
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after second hit");
        assertEquals(1, winnerId, "WinnerId should be 1 after Tank 2 is destroyed");
        assertEquals(0, projectiles.size(), "Projectile should be removed after collision");
    }
}