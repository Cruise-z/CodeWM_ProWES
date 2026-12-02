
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
        // Tank 1 position should remain (1,1) as it was blocked by obstacle.
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture.
        // Tank 1 is at (1,1) facing EAST; Tank 2 is at (5,1) facing WEST, both with health=2.
        Main.Arena arena = new Main.Arena();

        // Actions: Tank 1 fires a projectile and advance it to hit Tank 2.
        // Observe the state after first and second hits.
        // Tank 1 fires a projectile at (2,1)
        arena.fire(1);
        // Advance the projectile in ticks to reach Tank 2.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Assertions:
        // Tank 2 health should now be 1, and no projectiles should remain.
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Repeat attack to destroy Tank 2.
        // Tank 1 fires a second projectile at (2,1)
        arena.fire(1);
        // Advance the second projectile in ticks to reach Tank 2.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Assertions:
        // Tank 2 should now be destroyed and is alive == false, and no projectiles should remain.
        // Tank 1 becomes the winner.
        assertNotNull(tank2);
        assertFalse(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());
        assertEquals(1, arena.getWinnerId());
    }
}