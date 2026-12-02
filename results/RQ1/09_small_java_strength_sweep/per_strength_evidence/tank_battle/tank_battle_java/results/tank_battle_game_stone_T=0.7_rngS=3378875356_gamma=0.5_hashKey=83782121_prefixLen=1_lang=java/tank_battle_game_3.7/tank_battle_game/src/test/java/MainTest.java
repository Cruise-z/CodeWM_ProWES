import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        Main main = new Main();
        Main.Arena arena = new Main.Arena();

        // Calls:
        // - A02: new Main.Arena().
        // - A13: arena.getWinnerId().
        // - A10: arena.getTanks().

        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.

        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial number of tanks should be 2");

        // Additional checks:
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist in the default fixture.");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST.");
        assertEquals(2, tank1.getHealth(), "Tank 1 initial health should be 2.");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist in the default fixture.");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST.");
        assertEquals(2, tank2.getHealth(), "Tank 2 initial health should be 2.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - A06: arena.turnRight(1) to face SOUTH.
        // - A07: arena.moveForward(1) attempts to move into (1,2).
        // - A11/A17/A18: arena.getTank(1).getX()/getY().

        arena.turnRight(1);
        arena.moveForward(1);

        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1.");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1.");
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 direction should now be SOUTH.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().

        // First hit
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2 health should be reduced to 1.");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after collision with obstacle.");

        // Second hit
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, tank2.isAlive(), "After second hit, Tank 2 should no longer be alive.");
        assertEquals(1, arena.getWinnerId(), "After destroying Tank 2, winnerId should be 1.");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after collision with obstacle.");
    }
}