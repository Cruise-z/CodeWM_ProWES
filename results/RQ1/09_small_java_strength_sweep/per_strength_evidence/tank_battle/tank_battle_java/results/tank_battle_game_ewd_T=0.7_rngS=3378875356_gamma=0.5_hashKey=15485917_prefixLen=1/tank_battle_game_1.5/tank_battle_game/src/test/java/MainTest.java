import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Calls:
        // A01: Main.main(new String[]{}).
        // A02: new Main.Arena().
        // A13: arena.getWinnerId().
        // A10: arena.getTanks().

        // Expected:
        // No exception thrown by main.
        // getWinnerId() returns -1.
        // getTanks().size() returns 2.
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A02: new Main.Arena().
        // A03: arena.reset().
        // A06: arena.turnRight(1) to face SOUTH.
        // A07: arena.moveForward(1) attempts to move into (1,2).
        // A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);

        // Expected:
        // getX() == 1, getY() == 1 (unchanged).
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A02: new Main.Arena().
        // A03: arena.reset().
        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, tank2.isAlive(), "Tank 2 should not be alive after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}