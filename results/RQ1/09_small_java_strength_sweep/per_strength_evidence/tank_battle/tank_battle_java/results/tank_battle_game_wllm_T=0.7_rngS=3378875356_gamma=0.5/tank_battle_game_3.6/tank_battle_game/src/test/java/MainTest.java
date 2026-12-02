
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // A01: Call main entry point method
        Main.main(new String[] {});
        
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A13: Check that the winner is not yet determined
        assertEquals(-1, arena.getWinnerId());

        // A10: Check that there are two tanks in the arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify initial state of tanks
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.EAST, 2, true);

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 2, true);
    }

    @Test
    void testMovementObstacleBlocking() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();

        // A03: Reset the arena to the initial state
        arena.reset();

        // A06: Turn Tank 1 to the SOUTH (from EAST)
        arena.turnRight(1);

        // A07: Attempt to move Tank 1 forward (which should be blocked by the obstacle at (1, 2))
        arena.moveForward(1);

        // A11: Check the position of Tank 1 (should be unchanged at (1, 1))
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.SOUTH, 2, true);
    }

    @Test
    void testProjectileHitAndWinner() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();

        // A03: Reset the arena to the initial state
        arena.reset();

        // A08: Tank 1 fires a projectile towards Tank 2
        arena.fire(1);

        // A09: Advance the game tick to move the projectile towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // A11, A20: Check that the health of Tank 2 is reduced to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 5, 1, Main.Direction.WEST, 1, true);

        // A12: Check that there are no active projectiles after the first hit
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // A08: Tank 1 fires another projectile towards Tank 2
        arena.fire(1);

        // A09: Advance the game tick to move the projectile towards Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // A20, A21: Check that the health of Tank 2 is reduced to 0 and it is not alive after the second hit
        assertNotNullTank(tank2, 5, 1, Main.Direction.WEST, 0, false);

        // A12: Check that there are no active projectiles after the second hit
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // A13: Check that the winner is Tank 1 (id 1)
        assertEquals(1, arena.getWinnerId());

        // A11: Check that there is only one tank left (Tank 1)
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(1, tanks.size());

        assertNotNullTank(tanks.get(0), 1, 1, Main.Direction.SOUTH, 2, true);
    }

    private void assertNotNullTank(Main.Tank tank, int id, int x, Main.Direction direction, int health, boolean isAlive) {
        assertEquals(id, tank.getId());
        assertEquals(x, tank.getX());
        assertEquals(direction, tank.getDirection());
        assertEquals(health, tank.getHealth());
        assertEquals(isAlive, tank.isAlive());
    }
}