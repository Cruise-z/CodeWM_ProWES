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
        arena.reset(); // Ensure the arena is initialized
        
        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1); // A06
        
        // Attempt to move Tank 1 forward (which should be blocked by the obstacle at (1,2))
        arena.moveForward(1); // A07
        
        // Check that Tank 1's position has not changed (still at (1,1))
        Main.Tank tank1 = arena.getTank(1); // A11
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain at 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset(); // Ensure the arena is initialized
        
        // Perform the first attack: Tank 1 fires at Tank 2
        arena.fire(1); // A08
        // Advance the game tick to process the projectile's movement (hit Tank 2 after 3 ticks)
        arena.tick(); // A09
        arena.tick(); // A09
        arena.tick(); // A09
        
        // Check that Tank 2's health was reduced from 2 to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2); // A11
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after the first hit");
        // Check that there are no active projectiles remaining
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "There should be no active projectiles after the first hit");

        // Perform the second attack: Tank 1 fires at Tank 2 again
        arena.fire(1); // A08
        // Advance the game tick to process the projectile's movement (hit Tank 2 after 3 ticks)
        arena.tick(); // A09
        arena.tick(); // A09
        arena.tick(); // A09
        
        // Check that Tank 2's health was reduced from 1 to 0 after the second hit and has been destroyed
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        // Check that the winner id is now Tank 1 (id 1)
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        // Check that there are no active projectiles remaining
        projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "There should be no active projectiles after the second hit");
    }
}