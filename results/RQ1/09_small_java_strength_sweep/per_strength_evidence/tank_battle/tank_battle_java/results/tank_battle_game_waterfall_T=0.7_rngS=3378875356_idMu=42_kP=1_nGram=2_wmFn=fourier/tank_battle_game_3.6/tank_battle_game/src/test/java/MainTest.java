import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls:
        // - A01: Main.main(new String[]{}).
        // - A02: new Main.Arena().
        // - A13: arena.getWinnerId().
        // - A10: arena.getTanks().
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.
        assertEquals(-1, winnerId, "Winner id should be -1 at the start of the game.");
        assertEquals(2, tanks.size(), "There should be exactly two tanks at the start of the game.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // - A06: arena.turnRight(1) to face SOUTH.
        // - A07: arena.moveForward(1) attempts to move into (1,2).
        // - A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();

        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, tank1X, "Tank 1's x-coordinate should remain 1 after attempting to move into an obstacle.");
        assertEquals(1, tank1Y, "Tank 1's y-coordinate should remain 1 after attempting to move into an obstacle.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        Main.Tank tank2 = arena.getTank(2);
        int tank2HealthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        boolean tank2IsAliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // Expected:
        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, tank2HealthAfterFirstHit, "Tank 2's health should be reduced to 1 after the first hit.");
        assertEquals(0, projectilesAfterFirstHit.size(), "No projectiles should remain after the first tick.");

        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(tank2IsAliveAfterSecondHit, "Tank 2 should be destroyed after the second hit.");
        assertEquals(1, winnerIdAfterSecondHit, "Player 1 should be the winner after destroying Tank 2.");
        assertEquals(0, projectilesAfterSecondHit.size(), "No projectiles should remain after the second tick.");
    }
}