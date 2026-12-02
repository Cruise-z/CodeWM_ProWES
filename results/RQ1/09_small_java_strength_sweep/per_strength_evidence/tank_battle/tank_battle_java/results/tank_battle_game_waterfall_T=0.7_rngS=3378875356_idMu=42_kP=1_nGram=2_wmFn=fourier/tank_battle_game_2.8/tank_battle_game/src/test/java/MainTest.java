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
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1); // A06: arena.turnRight(1) to face SOUTH
        // Move Tank 1 forward
        arena.moveForward(1); // A07: arena.moveForward(1) attempts to move into (1,2)

        // Assert position unchanged
        Main.Tank tank1 = arena.getTank(1); // A11: arena.getTank(1)
        assertEquals(1, tank1.getX(), "Tank 1 X position should remain 1"); // A17: tank.getX()
        assertEquals(1, tank1.getY(), "Tank 1 Y position should remain 1"); // A18: tank.getY()
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2

        // First attack: Fire from Tank 1
        arena.fire(1); // A08: arena.fire(1)
        // Advance all projectiles three times
        for (int i = 0; i < 3; i++) {
            arena.tick(); // A09: arena.tick()
        }
        // Observe state after first hit
        Main.Tank tank2 = arena.getTank(2); // A11: arena.getTank(2)
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2 health should be 1"); // A20: tank.getHealth()
        assertEquals(0, arena.getProjectiles().size(), "After first hit, there should be no projectiles left"); // A12: arena.getProjectiles()

        // Second attack: Fire from Tank 1
        arena.fire(1); // A08: arena.fire(1)
        // Advance all projectiles three times
        for (int i = 0; i < 3; i++) {
            arena.tick(); // A09: arena.tick()
        }
        // Observe state after second hit
        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should not be alive"); // A21: tank.isAlive()
        assertEquals(1, arena.getWinnerId(), "After second hit, winner id should be 1"); // A13: arena.getWinnerId()
        assertEquals(0, arena.getProjectiles().size(), "After second hit, there should be no projectiles left"); // A12: arena.getProjectiles()
    }
}