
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
        
        // A08: Tank 1 fires a projectile at Tank 2
        arena.fire(1);
        // A09: Tick the arena 3 times to advance the projectile towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // A11: Check Tank 2's health should be reduced by 1 after the first hit
        Main.Tank tank = arena.getTank(2);
        assertEquals(1, tank.getHealth());
        // A12: Check that there are no projectiles remaining
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // A08: Tank 1 fires another projectile at the now weakened Tank 2
        arena.fire(1);
        // A09: Tick the arena 3 more times to deliver the final hit
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // A20: Check Tank 2's health should be reduced to 0 after the second hit
        assertEquals(0, tank.getHealth());
        // A21: Check that Tank 2 is not alive after the final hit
        assertFalse(tank.isAlive());
        // A12: Check that there are no projectiles remaining
        assertEquals(0, projectiles.size());

        // A13: Check that the winner is Tank 1 (id 1)
        assertEquals(1, arena.getWinnerId());
    }
}