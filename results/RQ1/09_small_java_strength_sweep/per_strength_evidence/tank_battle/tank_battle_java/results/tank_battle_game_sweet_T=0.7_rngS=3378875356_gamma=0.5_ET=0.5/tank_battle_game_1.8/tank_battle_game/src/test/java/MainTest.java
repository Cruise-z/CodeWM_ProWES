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
        
        // Verify the initial state
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify the position of Tank 1 remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state three ticks to allow the projectile to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the health of Tank 2 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after the first hit");

        // Verify there are no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles after the first hit");

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state three ticks to allow the projectile to hit Tank 2 again
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed after the second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");

        // Verify Tank 1 is the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");

        // Verify there are no active projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles after the second hit");
    }
}