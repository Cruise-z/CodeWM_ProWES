
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // A01: Call main entry point
        Main.main(new String[]{});
        
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A13: Check that the winner id is -1 initially
        assertEquals(-1, arena.getWinnerId());
        
        // A10: Check that there are 2 tanks in the arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }
    
    @Test
    void testMovementObstacleBlocking() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A03: Reset the arena to the initial state
        arena.reset();
        
        // A06: Turn Tank 1 right (from EAST to SOUTH)
        arena.turnRight(1);
        
        // A07: Attempt to move Tank 1 forward (which should be blocked by the obstacle at (1,2))
        arena.moveForward(1);
        
        // A11: Get Tank 1 and check its coordinates
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX());
        assertEquals(1, tank.getY()); // Position remains (1,1)
    }
    
    @Test
    void testProjectileHitAndWinner() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A03: Reset the arena to the initial state
        arena.reset();
        
        // First attack: Tank 1 fires at Tank 2
        // A08: Tank 1 fires
        arena.fire(1);
        // A09: Advance the projectiles
        arena.tick(); arena.tick(); arena.tick(); // Projectile travels three steps: (2,1), (3,1), (4,1), (5,1)
        
        // A11: Check Tank 2's health (should be reduced by 1)
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        
        // A12: Check that there are no projectiles remaining
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
        
        // Second attack: Tank 1 fires at Tank 2 again
        // A08: Tank 1 fires
        arena.fire(1);
        // A09: Advance the projectiles
        arena.tick(); arena.tick(); arena.tick(); // Projectile travels three steps: (2,1), (3,1), (4,1), (5,1)
        
        // A11: Check Tank 2's health (should be reduced to 0)
        assertEquals(0, tank2.getHealth());
        
        // A21: Check that Tank 2 is not alive
        assertFalse(tank2.isAlive());
        
        // A20: Check that there are no projectiles remaining
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
        
        // A13: Check that the winner id is now Tank 1 (id 1)
        assertEquals(1, arena.getWinnerId());
    }
}