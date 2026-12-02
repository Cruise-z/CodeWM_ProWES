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
        
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1); // A06
        
        // Move Tank 1 forward, which should block due to the obstacle at (1,2)
        arena.moveForward(1); // A07
        
        // Verify Tank 1's position has not changed (still at (1,1))
        Main.Tank tank1 = arena.getTank(1); // A11
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain at 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset(); // Ensure the arena is in its initial state
        
        // Have Tank 1 fire a projectile at Tank 2
        arena.fire(1); // A08
        
        // Advance the game tick to let the projectile hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // A09
        }
        
        // Verify Tank 2's health is reduced to 1 and the projectile has been removed
        Main.Tank tank2 = arena.getTank(2); // A11
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive");
        assertEquals(0, arena.getProjectiles().size(), "There should be no active projectiles after the first hit");

        // Have Tank 1 fire another projectile at Tank 2
        arena.fire(1); // A08
        
        // Advance the game tick to let the projectile hit Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick(); // A09
        }
        
        // Verify Tank 2's health is now 0 and the winner id is Tank 1
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be reduced to 0");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1");
        assertEquals(0, arena.getProjectiles().size(), "There should be no active projectiles after the second hit");
    }
}