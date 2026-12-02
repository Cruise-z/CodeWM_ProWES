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
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 after construction.");
        
        // Check that there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks in the default fixture.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset to ensure a clean state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should block movement because of the obstacle at (1,2)
        arena.moveForward(1);

        // Check that Tank 1's position remained (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1 after blocked movement.");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1 after blocked movement.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to ensure a clean state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 fire at Tank 2
        arena.fire(1);

        // Advance 3 ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Check that Tank 2's health was reduced from 2 to 1 after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit.");

        // Check that the projectiles list is currently empty
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "There should be no active projectiles after first hit and cleanup.");

        // Have Tank 1 fire at Tank 2 again
        arena.fire(1);

        // Advance 3 ticks to let the projectile reach Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Check that Tank 2's health was reduced from 1 to 0 and hence dead
        assertFalse(tank2.isAlive(), "Tank 2 should have zero health and hence be non-alive after second hit.");

        // Check that the winner now has an id of 1 as the survivor
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2.");

        // Check that the projectiles list is currently empty
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "There should be no active projectiles after second hit and cleanup.");
    }
}