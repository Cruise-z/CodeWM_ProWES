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
        
        // Attempt to move Tank 1 forward
        arena.moveForward(1); // A07
        
        // Verify Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1); // A11
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1 after attempting to move into an obstacle");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1 after attempting to move into an obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset(); // Ensure the arena is initialized
        
        // Make two successful shots from Tank 1 to Tank 2
        
        // First attack
        arena.fire(1); // A08
        // Advance the projectiles three ticks
        arena.tick(); // A09
        arena.tick(); // A09
        arena.tick(); // A09
        
        // Verify Tank 2 health is reduced to 1 and projectiles list is empty
        Main.Tank tank2 = arena.getTank(2); // A11
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2 health should be 1");
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Second attack
        arena.fire(1); // A08
        // Advance the projectiles three ticks
        arena.tick(); // A09
        arena.tick(); // A09
        arena.tick(); // A09

        // Verify Tank 2 is destroyed and the winner is Tank 1, also verify projects list is empty
        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        assertEquals(0, projects.size(), "Projectiles list should be empty after second hit");
    }
}