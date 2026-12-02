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
        // Construct a fresh Arena and reset it to ensure default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should block movement into obstacle at (1,2)
        arena.moveForward(1);
        
        // Verify position remained unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to ensure default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // First attack: Tank 1 fires
        arena.fire(1);
        // Advance simulation 3 ticks to let projectile reach (2,1)
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 health == 1 after first hit and projectile was removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Second attack: Tank 1 fires again
        arena.fire(1);
        // Advance simulation 3 ticks to let projectile reach (5,1)
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 is no longer alive, tank1 is winner, and projectile was removed
        assertFalse(tank2.isAlive());
        assertTrue(arena.getTank(1).isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}