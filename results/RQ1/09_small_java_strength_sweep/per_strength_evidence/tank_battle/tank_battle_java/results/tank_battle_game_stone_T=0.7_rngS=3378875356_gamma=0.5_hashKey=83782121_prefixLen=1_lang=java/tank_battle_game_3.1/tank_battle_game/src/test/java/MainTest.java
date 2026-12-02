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

        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).

        assertEquals(1, x, "Tank 1 x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1 y-coordinate should remain 1");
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

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        assertEquals(1, healthAfterFirstHit, "Tank 2 health should be 1 after first hit");
        assertEquals(0, projectilesAfterFirstHit.size(), "No projectiles should remain after collision");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        boolean isTank2AliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        assertFalse(isTank2AliveAfterSecondHit, "Tank 2 should not be alive after second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Tank 1 should be the winner after second hit");
        assertEquals(0, projectilesAfterSecondHit.size(), "No projectiles should remain after collision");
    }
}