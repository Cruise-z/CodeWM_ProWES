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
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Turn Tank 1 to the SOUTH direction
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should block due to the obstacle at (1,2)
        arena.moveForward(1);
        
        // Verify the position of Tank 1 remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state by three ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2's health is reduced to 1 and no projectiles remain
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the game state by three ticks
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed, Tank 1 is the winner, and no projectiles remain
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}