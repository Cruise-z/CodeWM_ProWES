
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntry() {
        // Fixture: None; tests entrypoint behavior.
        // Call Main.main(new String[]{}) which returns immediately without side effects.
        Main.main(new String[]{});

        // Construct a fresh Arena via new Main.Arena().
        Main.Arena arena = new Main.Arena();

        // Verify default state after construction.
        assertEquals(-1, arena.getWinnerId()); // winnerId == -1
        assertEquals(2, arena.getTanks().size()); // exactly 2 tanks

        // Verify tanks' positions and states.
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1);
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(Main.Arena.INITIAL_HEALTH, tank1.getHealth());
        assertTrue(tank1.isAlive());

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(Main.Arena.INITIAL_HEALTH, tank2.getHealth());
        assertTrue(tank2.isAlive());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with default reset fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Initial positions: Tank 1 at (1,1) facing EAST, Obstacles include (1,2).
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection());

        // Action sequence: Turn Tank 1 right to face SOUTH, then move forward.
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());

        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default reset fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Initial positions: Tank 1 at (1,1) facing EAST, Tank 2 at (5,1) facing WEST, both with health=2.
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        assertEquals(Main.Arena.INITIAL_HEALTH, arena.getTank(1).getHealth());
        assertEquals(Main.Arena.INITIAL_HEALTH, arena.getTank(2).getHealth());

        // Action sequence: Fire from Tank 1, then tick 3 times.
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        Main.Projectile projectile = arena.getProjectiles().get(0);
        assertEquals(1, projectile.getOwnerId());
        assertEquals(2, projectile.getX());
        assertEquals(1, projectile.getY());
        assertEquals(Main.Direction.EAST, projectile.getDirection());

        // Advance projectiles 3 times.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(0, arena.getProjectiles().size()); // Projectiles should be removed after hitting the target.
        assertEquals(Main.Arena.INITIAL_HEALTH - 1, arena.getTank(2).getHealth()); // Tank 2 health should be reduced by 1.
        assertTrue(arena.getTank(2).isAlive()); // Tank 2 should still be alive.

        // Repeat attack to destroy Tank 2.
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(0, arena.getProjectiles().size()); // Projectiles should be removed after hitting the target.
        assertEquals(Main.Arena.INITIAL_HEALTH - 2, arena.getTank(2).getHealth()); // Tank 2 health should be reduced by another 1.
        assertFalse(arena.getTank(2).isAlive()); // Tank 2 should be destroyed.
        assertEquals(1, arena.getWinnerId()); // Tank 1 is the winner.
        assertEquals(1, arena.getTanks().size()); // Only one tank remains alive.
    }
}