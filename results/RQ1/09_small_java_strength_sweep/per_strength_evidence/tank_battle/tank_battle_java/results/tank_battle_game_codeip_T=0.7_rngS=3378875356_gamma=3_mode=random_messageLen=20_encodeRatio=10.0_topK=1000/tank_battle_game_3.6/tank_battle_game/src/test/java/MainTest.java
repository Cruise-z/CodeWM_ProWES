
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntry() {
        // Fixture: None; tests entrypoint behavior.
        // Call Main.main(new String[]{}) which returns immediately without effect
        Main.main(new String[]{});

        // Construct a fresh Arena via new Main.Arena().
        Main.Arena arena = new Main.Arena();

        // Check initial default state of arena: winnerId == -1 and exactly 2 tanks.
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with default fixture.
        // Tank 1 is at (1,1) facing EAST; obstacle includes (1,2).
        Main.Arena arena = new Main.Arena();

        // Actions: Turn Tank 1 right to face SOUTH, then move forward.
        // This will try to move into (1,2), which is blocked.
        arena.turnRight(1);
        arena.moveForward(1);

        // Assertions:
        // Tank 1 position should remain (1,1) as it was blocked.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture.
        // Tank 1 is at (1,1) facing EAST, Tank 2 is at (5,1) facing WEST, both with health 2.
        Main.Arena arena = new Main.Arena();

        // Action 1: Have Tank 1 fire at Tank 2.
        // Spawned projectile will be at (2,1) and moving EAST.
        // Advance the arena state three ticks to allow projectile travel.
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Assertions 1:
        // Tank 2 should take 1 damage (health 2 -> 1) and projectile should be destroyed.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        // Action 2: Have Tank 1 fire at Tank 2 again.
        // Spawned projectile will be at (2,1) and moving EAST.
        // Advance the arena state three ticks to allow projectile travel.
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Assertions 2:
        // Tank 2 should take 1 damage (health 1 -> 0) and be destroyed.
        // Projectiles should be destroyed and no more tanks should remain.
        // Tank 1 is the only tank remaining alive, setting winnerId = 1.
        assertEquals(0, tank2.getHealth());
        assertFalse(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());
        assertEquals(1, arena.getWinnerId());
    }
}