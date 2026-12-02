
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
        arena.turnRight(1); // Rotate Tank 1 to the SOUTH (EAST to SOUTH)
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());
        
        // A07: Attempt to move Tank 1 forward (which should hit an obstacle at (1,2))
        arena.moveForward(1);
        
        // A11, A17, A18: Check that Tank 1's position has not changed
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }
    
    @Test
    void testProjectileHitAndWinner() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A03: Reset the arena to the initial state
        arena.reset();
        
        // A08, A09: Make two successful shots from Tank 1 to Tank 2
        // A09: Advance the state 3 times to resolve the shot (hits Tank 2 at health=1)
        // A09: Advance the state 3 more times to resolve the shot (hits Tank 2 at health=0 and destroys Tank 2)
        for (int i = 0; i < 2; i++) {
            arena.fire(1); // A08
            for (int tick = 0; tick < 3; tick++) {
                arena.tick(); // A09
            }
        }
        
        // A11, A20: Check that the health of Tank 2 is now 0 and it's dead
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth());
        assertFalse(tank2.isAlive());
        
        // A12: Check that the projectiles list is now empty
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
        
        // A13: Check that the winner is Tank 1 (id 1)
        assertEquals(1, arena.getWinnerId());
    }
}