import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method which constructs an Arena and returns immediately
        Main.main(new String[]{});
        
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        
        // Verify the winner id is -1 (no winner yet)
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        
        // Verify there are exactly 2 tanks in the arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in the arena initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset(); // Ensure the arena is in its initial state
        
        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1); // A06
        
        // Attempt to move Tank 1 forward, which should block due to the obstacle at (1,2)
        arena.moveForward(1); // A07
        
        // Verify the position of Tank 1 remains (1,1)
        Main.Tank tank1 = arena.getTank(1); // A11
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1 after blocked movement attempt");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1 after blocked movement attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset(); // Ensure the arena is in its initial state
        
        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1); // A08
        
        // Advance the game tick to let the projectile hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // A09
        }
        
        // Verify Tank 2's health is reduced from 2 to 1 and the projectile has been removed
        Main.Tank tank2 = arena.getTank(2); // A11
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after taking 1 damage");
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after collision");
        
        // Fire another projectile from Tank 1 to hit Tank 2 again
        arena.fire(1); // A08
        
        // Advance the game tick to let the projectile hit Tank 2 and destroy it
        for (int i = 0; i < 3; i++) {
            arena.tick(); // A09
        }
        
        // Verify Tank 2 is no longer alive and Tank 1 is declared the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after taking 2 damage");
        assertTrue(tank2.getHealth() <= 0, "Tank 2 health should be 0 or less");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after collision");
    }
}