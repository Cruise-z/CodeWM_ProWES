
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Constructing a fresh Arena to check its initial state
        Main.Arena testArena = new Main.Arena();
        
        assertEquals(-1, testArena.getWinnerId(), "Initial winner ID should be -1");
        List<Main.Tank> tanks = testArena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);
        
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the projectiles for 3 ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2's health should be reduced to 1");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "All projectiles should be removed after hitting the target");

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the projectiles for 3 more ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "All projectiles should be removed after hitting the target");
    }
}