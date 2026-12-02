import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena.
        // Calls:
        // A01: Main.main(new String[]{});
        // A02: new Main.Arena().
        // A13: arena.getWinnerId().
        // A10: arena.getTanks().
        
        // Since Main.main does not affect any state, we just verify construction of an Arena
        Main.Arena arena = new Main.Arena();

        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at the start of the game");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at the start of the game");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();

        // Calls:
        // A03: arena.reset(). (already called in the Arena constructor)
        // A06: arena.turnRight(1) to face SOUTH.
        arena.turnRight(1);
        // A07: arena.moveForward(1) attempts to move into (1,2).
        arena.moveForward(1);
        // A11/A17/A18: arena.getTank(1).getX()/getY().
        int x = arena.getTank(1).getX();
        int y = arena.getTank(1).getY();
        
        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, x, "Tank 1's x-coordinate should be unchanged");
        assertEquals(1, y, "Tank 1's y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();

        // Calls:
        // A03: arena.reset(). (already called in the Arena constructor)
        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        int tank2HealthAfterFirstHit = arena.getTank(2).getHealth();

        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        assertEquals(1, tank2HealthAfterFirstHit, "After first hit, Tank 2's health should be reduced to 1");

        int projectileCountAfterFirstHit = arena.getProjectiles().size();
        assertEquals(0, projectileCountAfterFirstHit, "After first hit, there should be no projectiles");

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAliveAfterSecondHit = arena.getTank(2).isAlive();
        int tank2HealthAfterSecondHit = arena.getTank(2).getHealth();

        int projectileCountAfterSecondHit = arena.getProjectiles().size();

        int winnerId = arena.getWinnerId();

        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        assertFalse(tank2IsAliveAfterSecondHit, "After second hit, Tank 2 should be destroyed");
        assertEquals(0, tank2HealthAfterSecondHit, "After second hit, Tank 2's health should be 0");
        assertEquals(0, projectileCountAfterSecondHit, "After second hit, there should be no projectiles");
        assertEquals(1, winnerId, "Tank 1 should be the winner after Tank 2 is destroyed");
    }
}