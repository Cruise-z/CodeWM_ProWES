import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        // Calls:
        // - A01: Main.main(new String[]{}).
        // - A02: new Main.Arena().
        // - A13: arena.getWinnerId().
        // - A10: arena.getTanks().
        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.
        // Derivation: A01 constructs an Arena and returns; no global state persists. A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.

        // Call to main should not throw exceptions and should return immediately.
        Main.main(new String[]{});

        // Create a new Arena instance.
        Main.Arena arena = new Main.Arena();

        // Assert the winner id is -1 (no winner initially).
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 after reset");

        // Assert the number of tanks is 2.
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks in the arena after reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - A06: arena.turnRight(1) to face SOUTH.
        // - A07: arena.moveForward(1) attempts to move into (1,2).
        // - A11/A17/A18: arena.getTank(1).getX()/getY().
        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).
        // Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).

        // Create a new Arena instance and reset it to default fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 right (facing SOUTH).
        arena.turnRight(1);

        // Move Tank 1 forward (should block at obstacle).
        arena.moveForward(1);

        // Get Tank 1 and assert its position.
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should not be null");

        // Assert Tank 1's position is unchanged at (1,1).
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after attempting to move into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        // Expected:
        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        // Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; collision removes the projectile and applies 1 damage (health: 2->1). Repeat sequence yields health: 1->0; Tank 2 destroyed; only Tank 1 remains alive, setting winnerId to 1.

        // Create a new Arena instance and reset it to default fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1.
        arena.fire(1);

        // Advance the tick three times to move the projectile.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Get Tank 2 and assert its health is 1.
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");

        // Assert Tank 2's health is 1 after the first hit.
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after the first hit");

        // Assert the number of projectiles is 0 after the first hit.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after the first hit");

        // Second attack: Fire from Tank 1.
        arena.fire(1);

        // Advance the tick three times to move the projectile.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Get Tank 2 again and assert its alive status.
        tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");

        // Assert Tank 2 is not alive after the second hit.
        assertEquals(false, tank2.isAlive(), "Tank 2 should be dead after the second hit");

        // Assert the winner id is 1 (Tank 1 wins).
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after the second hit");

        // Assert the number of projectiles is 0 after the second hit.
        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after the second hit");
    }
}