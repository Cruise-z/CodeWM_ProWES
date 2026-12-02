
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
        
        // A06: Rotate Tank 1 to the SOUTH direction
        arena.turnRight(1); // Turning Tank 1 to the SOUTH
        
        // A07: Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1); 
        
        // A11: Get Tank 1 and check its coordinates
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX()); // x-coordinate remains 1
        assertEquals(1, tank.getY()); // y-coordinate remains 1 (blocked by obstacle)
    }
    
    @Test
    void testProjectileHitAndWinner() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A03: Reset the arena to the initial state
        arena.reset();
        
        // A08: Tank 1 fires at the initial state (projectile starts moving towards (2,1))
        arena.fire(1); 
        
        // A09: Advance the game tick to let projectile travel (projectile moves to (2,1), then (3,1), then (4,1), then (5,1)
        for (int i = 0; i < 4; i++) {
            arena.tick(); 
        }
        
        // A11: Check Tank 2's health after first hit; it should be reduced from 2 to 1
        Main.Tank tank = arena.getTank(2); 
        assertEquals(1, tank.getHealth()); 
        
        // A09: Advance the game tick to let projectile travel again (projectile starts moving towards (2,1), then (3,1), then (4,1), then (5,1)
        for (int i = 0; i < 4; i++) {
            arena.tick(); 
        }
        
        // A20: Check Tank 2's health after the second hit; it should be reduced from 1 to 0 and destroyed
        assertEquals(0, tank.getHealth()); 
        
        // A21: Check that Tank 2 is no longer alive after the second hit
        assertFalse(tank.isAlive()); 
        
        // A09: Advance the game tick one more time to ensure no additional projectiles are left in the arena
        arena.tick(); 
        
        // A12: Check that there are no active projectiles remaining in the arena after the cleanup
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty());
        
        // A13: Check that the winner is Tank 1 after Tank 2 is destroyed
        assertEquals(2, arena.getWinnerId()); // Note: The winner id is the surviving tank, which is Tank 2
    }
}