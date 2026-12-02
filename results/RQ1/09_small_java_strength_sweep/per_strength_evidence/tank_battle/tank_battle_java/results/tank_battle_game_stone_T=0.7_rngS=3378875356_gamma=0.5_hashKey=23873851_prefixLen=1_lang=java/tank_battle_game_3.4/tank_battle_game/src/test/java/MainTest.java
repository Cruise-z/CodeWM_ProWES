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
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should be facing SOUTH after turning");

        // Attempt to move Tank 1 into obstacle at (1,2).
        arena.moveForward(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Validate that Tank 1 is at the same position.
        assertEquals(1, x, "Tank 1 x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to default state.
        arena.reset();

        // First attack: Fire from Tank 1 and advance projectiles three ticks.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate that Tank 2 takes 1 damage and the projectile is removed.
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after one hit");
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after hit");

        // Second attack: Fire from Tank 1 and advance projectiles three ticks.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate that Tank 2 is destroyed and Tank 1 is declared winner.
        int winnerId = arena.getWinnerId();
        boolean tank2Alive = tank2.isAlive();
        List<Main.Projectile> remainingProjectiles = arena.getProjectiles();
        assertFalse(tank2Alive, "Tank 2 should be dead");
        assertEquals(1, winnerId, "WinnerId should be 1 after two successful hits");
        assertEquals(0, remainingProjectiles.size(), "There should be no remaining projectiles after second hit");
    }
}