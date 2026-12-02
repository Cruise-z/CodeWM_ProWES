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
        
        // Construct a fresh Arena manually for verification
        Main.Arena arena = new Main.Arena();
        
        // Verify default state: winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should block movement into the obstacle at (1,2)
        arena.moveForward(1);
        
        // Verify that Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        
        // Advance the projectiles three ticks to collide with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Verify that Tank 2's health is reduced to 1 and projectile list is empty
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
        
        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);
        
        // Advance the projectiles three ticks to collide with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Verify that Tank 2 is destroyed, projectile list is empty, and winnerId is 1
        assertFalse(tank2.isAlive());
        assertEquals(0, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());
        assertEquals(1, arena.getWinnerId());
    }
}