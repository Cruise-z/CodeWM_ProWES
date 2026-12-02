import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls:
        // A01: Main.main(new String[]{}).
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
        // - getTanks().size() returns 2.
        assertEquals(-1, winnerId, "Winner ID should be -1 after arena reset");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks after arena reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Calls:
        // A02: new Main.Arena().
        Main.Arena arena = new Main.Arena();

        // A03: arena.reset().
        arena.reset();

        // A06: arena.turnRight(1) to face SOUTH.
        arena.turnRight(1);

        // A07: arena.moveForward(1) attempts to move into (1,2).
        arena.moveForward(1);

        // A11/A17/A18: arena.getTank(1).getX()/getY().
        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, x, "Tank 1's x-coordinate should remain 1 after attempting to move into an obstacle");
        assertEquals(1, y, "Tank 1's y-coordinate should remain 1 after attempting to move into an obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Calls:
        // A02: new Main.Arena().
        Main.Arena arena = new Main.Arena();

        // A03: arena.reset().
        arena.reset();

        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        boolean isAliveAfterSecondHit = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // Expected:
        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertEquals(1, healthAfterFirstHit, "Tank 2's health should be 1 after the first hit");
        assertEquals(0, projectilesAfterFirstHit.size(), "There should be no projectiles after the first hit");

        assertEquals(false, isAliveAfterSecondHit, "Tank 2 should be dead after the second hit");
        assertEquals(1, winnerId, "Player 1 should be the winner after the second hit");
        assertEquals(0, projectilesAfterSecondHit.size(), "There should be no projectiles after the second hit");
    }

    @Test
    public void testInvalidTankId() {
        // Calls:
        // A02: new Main.Arena().
        Main.Arena arena = new Main.Arena();

        // A03: arena.reset().
        arena.reset();

        // Expect an IllegalArgumentException when trying to get a non-existent tank
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            arena.getTank(3); // Invalid tank id
        });

        // Expected:
        // - IllegalArgumentException with message "Tank with id 3 does not exist."
        String expectedMessage = "Tank with id 3 does not exist.";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage, "Exception message should match expected message");
    }
}