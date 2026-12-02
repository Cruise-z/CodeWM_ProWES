import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method
        Main.main(new String[]{});
        
        // Construct a fresh Arena
        Main.Arena arena = new Main.Arena();
        
        // Assertions
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward (should be blocked by obstacle at (1,2))
        arena.moveForward(1);
        
        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's X position should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's Y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game tick three times
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Check Tank 2's health after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after collision");
        
        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game tick three times
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Check Tank 2's health and alive status after the second hit
        assertEquals(0, tank2.getHealth(), "Tank 2's health should be reduced to 0 after second hit");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after collision");
        assertEquals(1, arena.getWinnerId(), "The winner should be Tank 1");
    }
}