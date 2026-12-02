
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
        
        // A06: Rotate Tank 1 to the SOUTH direction again to ensure correctness
        arena.turnRight(1); 
        
        // A07: Attempt to move Tank 1 forward (which should be blocked by the obstacle at (1,2))
        arena.moveForward(1);
        
        // A11, A17, A18: Check that the position of Tank 1 remains (1,1)
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX());
        assertEquals(1, tank.getY());
    }
    
    @Test
    void testProjectileHitAndWinner() {
        // A02: Create a new Arena instance
        Main.Arena arena = new Main.Arena();
        
        // A03: Reset the arena to the initial state
        arena.reset();

        // A08: Tank 1 fires in its current direction (EAST)
        arena.fire(1);

        // A09: Advance the game tick to let projectile travel towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Projectile travels three cells from (2,1) -> (4,1) -> (5,1)
        }
        
        // A11, A20: Check that Tank 2's health is now reduced to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        // A09: Advance the game tick again to clear the destroyed projectile and prepare for a second shot
        for (int i = 0; i < 2; i++) {
            arena.tick(); // No new actions needed as the current projectile has already hit and been removed
        }
        
        // A08: Tank 1 fires another shot to kill Tank 2
        arena.fire(1);

        // A09: Advance the game tick to let projectile travel towards and hit Tank 2
        for (int i = 0; i < 4; i++) {
            arena.tick(); // Projectile travels three cells from (2,1) -> (4,1) -> (5,1), hitting and destroying Tank 2 on its last position at (5,1)
        }
        
        // A20, A21: Check that Tank 2's health is now reduced to 0 and it is not alive after the second hit
        assertFalse(tank2.isAlive()); // tank2 is dead
        assertEquals(0, tank2.getHealth()); // tank2's health should be 0

        // A12: Check that there are no active projectiles remaining in the arena
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // A13: Check that the winner is Tank 1 (id 1)
        assertEquals(1, arena.getWinnerId()); // tank1 is the winner
    }
}