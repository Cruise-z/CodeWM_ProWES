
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
        // A13: Check that the winner id is -1 (no winner yet)
        assertEquals(-1, arena.getWinnerId());
        // A10: Check that there are exactly 2 tanks
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    void testMovementObstacleBlocking() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        // A03: Reset the arena to the initial state
        arena.reset();
        // A06: Rotate Tank 1 (id 1) right (from EAST to SOUTH)
        arena.turnRight(1);
        // A07: Attempt to move Tank 1 forward (which should be blocked by the obstacle at (1,2))
        arena.moveForward(1);

        // A11: Retrieve Tank 1 and check its coordinates
        Main.Tank tank = arena.getTank(1);

        // A17: Check that the x-coordinate remains 1 (no change due to the obstacle)
        assertEquals(1, tank.getX());
        // A18: Check that the y-coordinate remains 1 (no change due to the obstacle)
        assertEquals(1, tank.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        // A03: Reset the arena to the initial state
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        // A08: Tank 1 fires
        arena.fire(1);
        // A09: Advance the game tick 3 times (projectile moves to the position of Tank 2)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        // A11: Retrieve Tank 2 and check its health
        Main.Tank tank2 = arena.getTank(2);

        // A20: Check that the health of Tank 2 is now 1 (after taking 1 damage)
        assertEquals(1, tank2.getHealth());
        // A12: Check that there are no active projectiles
        assertEquals(0, arena.getProjectiles().size());

        // Second attack: Tank 1 fires at the now-weakened Tank 2
        // A08: Tank 1 fires
        arena.fire(1);
        // A09: Advance the game tick 3 times (projectile moves to the position of Tank 2)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        // A20: Check that the health of Tank 2 is now 0 (destroyed after taking 2 damage)
        assertEquals(0, tank2.getHealth());
        // A21: Check that Tank 2 is no longer alive
        assertFalse(tank2.isAlive());
        // A12: Check that there are no active projectiles
        assertEquals(0, arena.getProjectiles().size());
        // A13: Check that the winner id is now Tank 1 (the surviving tank)
        assertEquals(1, arena.getWinnerId());
    }
}