import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena.
        // Calls:
        // A01: Main.main(new String[]{});
        Main.main(new String[]{});
        // A02: new Main.Arena().
        Main.Arena arena = new Main.Arena();
        // A13: arena.getWinnerId().
        int winnerId = arena.getWinnerId();
        // A10: arena.getTanks().
        List<Main.Tank> tanks = arena.getTanks();

        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        assertEquals(-1, winnerId, "Winner id should be -1 at reset state.");
        // - getTanks().size() returns 2.
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset state.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A06: arena.turnRight(1) to face SOUTH.
        arena.turnRight(1);
        // A07: arena.moveForward(1) attempts to move into (1,2).
        arena.moveForward(1);
        // A11/A17/A18: arena.getTank(1).getX()/getY().
        int x = arena.getTank(1).getX();
        int y = arena.getTank(1).getY();

        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, x, "Tank 1's x-coordinate should be unchanged at 1.");
        assertEquals(1, y, "Tank 1's y-coordinate should be unchanged at 1.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        int tank2HealthAfterFirstHit = arena.getTank(2).getHealth();
        int projectileCountAfterFirstHit = arena.getProjectiles().size();

        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, tank2HealthAfterFirstHit, "Tank 2's health should be 1 after first hit.");
        assertEquals(0, projectileCountAfterFirstHit, "Projectiles list should be empty after first hit.");

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        boolean tank2IsAliveAfterSecondHit = arena.getTank(2).isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        int projectileCountAfterSecondHit = arena.getProjectiles().size();

        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(tank2IsAliveAfterSecondHit, "Tank 2 should be destroyed after second hit.");
        assertEquals(1, winnerIdAfterSecondHit, "Winner id should be 1 as Tank 2 is destroyed.");
        assertEquals(0, projectileCountAfterSecondHit, "Projectiles list should be empty after second hit.");
    }
}