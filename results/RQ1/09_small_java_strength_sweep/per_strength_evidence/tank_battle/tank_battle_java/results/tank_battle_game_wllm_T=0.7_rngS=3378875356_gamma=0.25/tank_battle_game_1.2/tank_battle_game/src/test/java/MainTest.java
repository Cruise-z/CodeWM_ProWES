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
        
        // Verify winnerId is -1 (no winner yet)
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        
        // Verify there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);
        
        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state three ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2's health is reduced to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after first hit");
        // Verify no projectiles remain after the first hit
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after first hit");
        
        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);
        // Advance the game state three ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 is destroyed and no longer alive
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        // Verify Tank 1 is declared the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");
        // Verify no projectiles remain after the second hit
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after second hit");
    }
}