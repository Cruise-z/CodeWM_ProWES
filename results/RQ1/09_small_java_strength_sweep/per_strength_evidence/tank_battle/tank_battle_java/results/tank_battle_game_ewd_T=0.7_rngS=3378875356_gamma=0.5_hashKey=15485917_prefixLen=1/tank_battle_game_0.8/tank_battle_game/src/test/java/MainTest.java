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
        
        // Advance the game state by 3 ticks to move the projectile towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Assert that Tank 2's health is reduced to 1 and no projectiles remain
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after one hit");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after hitting Tank 2");
        
        // Fire another projectile from Tank 1
        arena.fire(1);
        
        // Advance the game state by 3 more ticks to move the projectile towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Assert that Tank 2 is destroyed and Tank 1 is the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after destroying Tank 2");
    }
}