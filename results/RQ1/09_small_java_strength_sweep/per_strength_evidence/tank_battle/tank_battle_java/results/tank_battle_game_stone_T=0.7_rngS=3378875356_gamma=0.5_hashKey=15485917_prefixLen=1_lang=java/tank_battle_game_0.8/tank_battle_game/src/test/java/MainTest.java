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
        
        // Assert that the winnerId is -1 (no winner yet)
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        
        // Assert that there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a new Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward into an obstacle at (1,2)
        arena.moveForward(1);
        
        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();
        
        // Assert that Tank 1's position remains unchanged at (1,1)
        assertEquals(1, x, "Tank 1's x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a new Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Fire a projectile from Tank 1
        arena.fire(1);
        
        // Advance the projectile three times to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Get Tank 2's health and check if it is still alive
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        boolean isAliveAfterFirstHit = tank2.isAlive();
        
        // Assert that Tank 2's health is reduced to 1 after the first hit
        assertEquals(1, healthAfterFirstHit, "Tank 2's health should be 1 after the first hit");
        assertTrue(isAliveAfterFirstHit, "Tank 2 should still be alive after the first hit");
        
        // Assert that there are no projectiles left
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after the first hit");
        
        // Fire another projectile from Tank 1
        arena.fire(1);
        
        // Advance the projectile three times to destroy Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Get Tank 2's health and check if it is still alive
        healthAfterFirstHit = tank2.getHealth();
        isAliveAfterFirstHit = tank2.isAlive();
        
        // Get the winner ID
        int winnerId = arena.getWinnerId();
        
        // Assert that Tank 2's health is reduced to 0 after the second hit
        assertEquals(0, healthAfterFirstHit, "Tank 2's health should be 0 after the second hit");
        assertFalse(isAliveAfterFirstHit, "Tank 2 should be destroyed after the second hit");
        
        // Assert that the winner ID is 1 (Tank 1 wins)
        assertEquals(1, winnerId, "Winner ID should be 1 (Tank 1)");
        
        // Assert that there are no projectiles left
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after the second hit");
    }
}