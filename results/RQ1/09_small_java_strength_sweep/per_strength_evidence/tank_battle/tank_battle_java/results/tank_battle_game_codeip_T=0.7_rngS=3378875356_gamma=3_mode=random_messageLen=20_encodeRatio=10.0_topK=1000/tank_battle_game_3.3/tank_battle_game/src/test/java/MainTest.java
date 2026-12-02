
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

        // Initial positions: Tank 1 at (1,1) facing EAST, obstacles include (1,2).
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());

        // Attempt to move into obstacle.
        // A06: arena.turnRight(1) to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection());

        // A07: arena.moveForward(1) attempts to move into (1,2), which is blocked.
        arena.moveForward(1);
        assertEquals(1, tank1.getX()); // position unchanged
        assertEquals(1, tank1.getY()); // position unchanged
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default reset fixture.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Initial positions: Tank 1 at (1,1) facing EAST, Tank 2 at (5,1) facing WEST, both with health=2.
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1);
        assertEquals(Main.Arena.INITIAL_HEALTH, tank1.getHealth());

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(Main.Arena.INITIAL_HEALTH, tank2.getHealth());

        // First attack: tank1 fires a projectile, which moves three ticks to hit tank2.
        // A08: arena.fire(1) creates a projectile at (2,1)
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        Main.Projectile proj = arena.getProjectiles().get(0);
        assertEquals(1, proj.getOwnerId());
        assertEquals(1, proj.getX());
        assertEquals(1, proj.getY());
        assertEquals(Main.Direction.EAST, proj.getDirection());

        // A09: arena.tick(); projectile moves to (2,1) then (3,1) then (4,1)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(1, arena.getProjectiles().size());
        proj = arena.getProjectiles().get(0);
        assertEquals(1, proj.getOwnerId());
        assertEquals(4, proj.getX());
        assertEquals(1, proj.getY());
        assertEquals(Main.Direction.EAST, proj.getDirection());

        // A09: arena.tick(); projectile moves to (5,1) and hits Tank2.
        arena.tick();

        // Verify state after first projectile hits Tank2.
        assertEquals(0, arena.getProjectiles().size()); // projectile removed upon collision with tank
        assertEquals(Main.Arena.INITIAL_HEALTH - 1, tank2.getHealth()); // tank takes 1 damage

        // Second attack: tank1 fires a second projectile, which moves three ticks to destroy tank2.
        // A08: arena.fire(1) creates another projectile at (2,1)
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        proj = arena.getProjectiles().get(0);
        assertEquals(1, proj.getOwnerId());
        assertEquals(1, proj.getX());
        assertEquals(1, proj.getY());
        assertEquals(Main.Direction.EAST, proj.getDirection());

        // A09: arena.tick(); projectile moves to (2,1) then (3,1) then (4,1)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(1, arena.getProjectiles().size());
        proj = arena.getProjectiles().get(0);
        assertEquals(1, proj.getOwnerId());
        assertEquals(4, proj.getX());
        assertEquals(1, proj.getY());
        assertEquals(Main.Direction.EAST, proj.getDirection());

        // A09: arena.tick(); projectile moves to (5,1) and destroys Tank2.
        arena.tick();

        // Verify state after second projectile hits Tank2.
        assertEquals(0, arena.getProjectiles().size()); // projectile removed upon collision with tank
        assertEquals(0, tank2.getHealth()); // tank takes additional 1 damage, destroyed
        assertFalse(tank2.isAlive()); // tank is dead
        assertEquals(1, arena.getWinnerId()); // tank1 is the winner

        // Verify that only tank1 remains in the arena.
        assertEquals(1, arena.getTanks().size());
        Main.Tank remainingTank = arena.getTank(1);
        assertNotNull(remainingTank);
        assertEquals(1, remainingTank.getId());
        assertEquals(Main.Arena.INITIAL_HEALTH, remainingTank.getHealth());
        assertTrue(remainingTank.isAlive());
    }
}