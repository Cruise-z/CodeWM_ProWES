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
        
        // Get Tank 1
        Main.Tank tank1 = arena.getTank(1);
        
        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        
        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);
        
        // Assert that Tank 1's position is unchanged at (1,1)
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a new Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Get Tank 1 and Tank 2
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);
        
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        
        // Advance the game state by 3 ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Assert that Tank 2's health is reduced to 1
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after one hit");
        
        // Assert that there are no remaining projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the first hit");
        
        // Fire from Tank 1 again towards Tank 2
        arena.fire(1);
        
        // Advance the game state by 3 ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Assert that Tank 2 is now destroyed (health <= 0)
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        
        // Assert that Tank 1 is the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");
        
        // Assert that there are no remaining projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the second hit");
    }
}