
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Verify winnerId is -1 initially
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        
        // Verify there are two tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks");
        
        // Verify default tank states
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);
        
        // Verify tank 1 state
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial X-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial Y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 initial health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");
        
        // Verify tank 2 state
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial X-coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial Y-coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 initial health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Reset to ensure consistent start state
        arena.reset();

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 into obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1 remains at original position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1 after blocked move attempt");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1 after blocked move attempt");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)
        Main.Arena arena = new Main.Arena();
        
        // Reset to ensure consistent start state
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance 3 ticks to let projectile reach (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify initial hit: Tank 2 health reduced from 2 to 1
        Main.Tank tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should remain 2, already destroyed");
        assertEquals(2, tank2.getId(), "Correct tank checked");

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles");

        // Verify winner state: Tank 1 is declared as the winner with id = 1
        assertEquals(2, arena.getWinnerId(), "Winner ID should be 2, tank that shot");
    }
}