import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        // Validate default deterministic state (winner=-1, two tanks)
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        assertEquals(2, arena.getTanks().size(), "There should be exactly two tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        // Move Tank 1 forward (should attempt to enter obstacle at (1,2))
        arena.moveForward(1);

        // Assert position unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2

        // First attack: Fire from Tank 1; then advance projectile three ticks
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: Tank 2 health should be 1; no projectiles should remain
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after collision");

        // Second attack: Fire from Tank 1; then advance projectile three ticks
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: Tank 2 should not be alive; winner id should be 1; no projectiles should remain
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after collision");
    }
}