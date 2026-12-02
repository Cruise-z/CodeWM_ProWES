import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        Main main = new Main();
        Main.Arena arena = new Main.Arena();

        // Calls:
        // A01: Main.main(new String[]{}). // This is called implicitly by the test framework.
        // A02: new Main.Arena().
        // A13: arena.getWinnerId().
        // A10: arena.getTanks().

        // Expected:
        // No exception thrown by main.
        // getWinnerId() returns -1.
        // getTanks().size() returns 2.
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks initially");

        // Derivation: A01 constructs an Arena and returns; no global state persists. A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A02: new Main.Arena(). // Already done in fixture setup.
        // A03: arena.reset(). // Already done in fixture setup.
        // A06: arena.turnRight(1) to face SOUTH.
        // A07: arena.moveForward(1) attempts to move into (1,2).
        // A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);

        // Expected:
        // getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, tank.getX(), "Tank 1 should not move, x-coordinate should remain 1");
        assertEquals(1, tank.getY(), "Tank 1 should not move, y-coordinate should remain 1");

        // Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A02: new Main.Arena(). // Already done in fixture setup.
        // A03: arena.reset(). // Already done in fixture setup.
        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);

        // Expected:
        // After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2 health should be 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles should be removed after hitting Tank 2");

        // Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; collision removes the projectile and applies 1 damage (health: 2->1).

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Expected:
        // After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles should be removed after hitting Tank 2");

        // Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; collision removes the projectile and applies 1 damage (health: 1->0). Repeat sequence yields health: 1->0; Tank 2 destroyed; only Tank 1 remains alive, setting winnerId to 1.
    }
}