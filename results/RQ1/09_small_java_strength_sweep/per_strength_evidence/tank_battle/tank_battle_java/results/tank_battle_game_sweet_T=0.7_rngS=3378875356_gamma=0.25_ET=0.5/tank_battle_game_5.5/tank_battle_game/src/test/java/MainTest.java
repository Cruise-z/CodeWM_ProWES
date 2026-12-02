import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and construct a fresh Arena to check its initial state
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        
        // Verify winner state is -1 initially
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 after resetting.");

        // Verify initial number of tanks is 2
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in the initial setup.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to ensure initial state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which is blocked by an obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1 remains at the same position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1 after blocked movement.");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1 after blocked movement.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to ensure initial state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 fire at Tank 2
        arena.fire(1);

        // Advance 3 ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1 after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after first hit.");

        // Verify no active projectiles are remaining in the arena
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles should remain after first hit.");

        // Have Tank 1 fire at Tank 2 again
        arena.fire(1);

        // Advance 3 ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is no longer alive
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after taking 2 hits.");

        // Verify no active projectiles are remaining in the arena
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles should remain after second hit.");

        // Verify winner state is set to Tank 1 as the survivor
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2.");
    }
}