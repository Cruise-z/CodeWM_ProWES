import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method, which constructs a fresh Arena and returns immediately
        Main.main(new String[]{});
        
        // Construct a fresh Arena manually for observation
        Main.Arena arena = new Main.Arena();
        
        // Check that the winnerId is -1 initially
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 initially");
        
        // Check that there are exactly 2 tanks in the Arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks in the Arena");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to its default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should block movement due to the obstacle at (1,2)
        arena.moveForward(1);
        
        // Check that Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's X-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to its default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);
        
        // Advance the projectiles for three ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Check that Tank 2's health is reduced to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        
        // Check that the projectiles list is empty after the first hit
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles after the first hit");
        
        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        
        // Advance the projectiles for three ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Check that Tank 2 is no longer alive after the second hit
        assertFalse(tank2.isAlive(), "Tank 2 should no longer be alive after the second hit");
        
        // Check that the winner id is set to 1 after destroying Tank 2
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        
        // Check that the projectiles list is empty after the second hit
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles after the second hit");
    }
}