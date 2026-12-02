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

        // Attempt to move Tank 1 forward, which should block at the obstacle at (1,2)
        arena.moveForward(1);

        // Verify that Tank 1's position remained unchanged at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1 after blocked movement.");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1 after blocked movement.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to ensure a clean state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 fire a projectile at Tank 2
        arena.fire(1);

        // Advance the projectiles for 3 ticks to ensure collision with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2's health was reduced to 1 after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after first projectile hit.");

        // Verify that the projectiles list is empty after first hit and cleanup
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles after first hit and cleanup.");

        // Have Tank 1 fire a second projectile at Tank 2
        arena.fire(1);

        // Advance the projectiles for 3 ticks to ensure collision with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2's health was reduced to 0 and is no longer alive after second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second projectile hit and have zero health.");

        // Verify that the projectiles list is empty after second hit and cleanup
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles after second hit and cleanup.");

        // Verify that the winner is Tank 1 after destroying Tank 2
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2.");
    }
}