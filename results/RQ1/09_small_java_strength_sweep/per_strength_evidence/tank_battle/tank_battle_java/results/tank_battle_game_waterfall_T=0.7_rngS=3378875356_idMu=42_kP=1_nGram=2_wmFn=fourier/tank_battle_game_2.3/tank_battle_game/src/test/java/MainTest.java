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
        arena.turnRight(1);
        // Move Tank 1 forward
        arena.moveForward(1);

        // Assert position unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2

        // First attack: Fire from Tank 1
        arena.fire(1);
        // Advance the tick three times to allow projectile to reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe Tank 2's health and projectile count
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2's health should be 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2");

        // Second attack: Fire from Tank 1
        arena.fire(1);
        // Advance the tick three times to allow projectile to reach Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe Tank 2's alive status, winner id, and projectile count
        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should be not alive");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2");
    }
}