
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // A01: Call main entry point
        Main.main(new String[]{});
        
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A13: Check that the winner id is -1 initially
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

        // A06: Turn Tank 1 to the SOUTH direction
        arena.turnRight(1);

        // A06: Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1, 2)
        arena.moveForward(1);

        // A11: Check Tank 1's new position, it should remain at (1, 1)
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

        // A09: Advance the game tick three times
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // A20: Check Tank 2's health, it should be reduced to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 5, 1, Main.Direction.WEST, 1, true);

        // A09: Advance the game tick three times again to deliver the second hit
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // A20: Check Tank 2's health, it should be reduced to 0 and destroyed after the second hit
        assertNotNullTank(tank2, 5, 1, Main.Direction.WEST, 0, false);

        // A20: Check that there are no active projectiles remaining
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty());

        // A13: Check that the winner id is now Tank 1, as Tank 2 was destroyed
        assertEquals(1, arena.getWinnerId());
    }

    private static void assertNotNullTank(Main.Tank tank, int id, int x, Main.Direction direction, int health, boolean isAlive) {
        assertEquals(id, tank.getId());
        assertEquals(x, tank.getX());
        assertEquals(direction, tank.getDirection());
        assertEquals(health, tank.getHealth());
        assertEquals(isAlive, tank.isAlive());
    }
}