
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and verify its behavior
        Main.main(new String[]{}); // This should not throw an exception

        // Construct a fresh Arena and verify its initial state
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());

        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify the initial state of both tanks
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(0, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(2, tank1.getHealth());
        assertTrue(tank1.isAlive());

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(0, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(2, tank2.getHealth());
        assertTrue(tank2.isAlive());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and verify its initial state
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());

        // Move Tank 1 into an obstacle
        arena.turnRight(1); // Face SOUTH
        arena.moveForward(1); // Attempt to move into (1,2), which is an obstacle
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(0, tank1.getY()); // Position remains (1,0)

        // Move Tank 1 into arena boundary
        for (int i = 0; i < 6; i++) {
            arena.moveForward(1); // Move forward 6 times
        }
        assertEquals(1, tank1.getX());
        assertEquals(Arena.ARENA_HEIGHT - 1, tank1.getY()); // Position remains (1,6), boundary blocked
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and verify its initial state
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());

        // Fire from Tank 1 towards Tank 2
        arena.fire(1); // Projectile starts at (2,0) facing EAST
        assertEquals(1, arena.getProjectiles().size());

        // Advance the game tick to hit Tank 2
        for (int i = 0; i < 4; i++) {
            arena.tick(); // Projectile moves to (6,0) then collides with Tank 2
        }
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth()); // Health reduced from 2 to 1
        assertFalse(arena.getProjectiles().isEmpty());

        // Advance another tick to hit Tank 2 again
        for (int i = 0; i < 4; i++) {
            arena.tick(); // Projectile starts anew and collides with Tank 2 again
        }
        assertEquals(0, tank2.getHealth()); // Health reduced from 1 to 0
        assertFalse(tank2.isAlive()); // Tank 2 is destroyed

        assertEquals(1, arena.getWinnerId()); // Tank 1 is the winner
        assertTrue(arena.getProjectiles().isEmpty()); // No projectiles remaining
    }
}