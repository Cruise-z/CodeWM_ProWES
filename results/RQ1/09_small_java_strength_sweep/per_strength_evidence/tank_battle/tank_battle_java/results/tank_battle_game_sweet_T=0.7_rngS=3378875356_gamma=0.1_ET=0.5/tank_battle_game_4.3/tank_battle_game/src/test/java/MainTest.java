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
        // Construct a fresh Arena via A02
        Main.Arena testArena = new Main.Arena();
        
        // Verify getWinnerId() returns -1
        assertEquals(-1, testArena.getWinnerId(), "Initial winner id should be -1");
        
        // Verify getTanks().size() returns 2
        List<Main.Tank> tanks = testArena.getTanks();
        assertEquals(2, tanks.size(), "Two tanks should be present initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset and rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        
        // Move Tank 1 forward, which should block due to obstacle at (1, 2)
        arena.moveForward(1);
        
        // Verify Tank 1 remains at the same position (1, 1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance projectiles for three ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 health is reduced to 1 after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        // Verify no projectiles remain
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after first hit and cleanup");

        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);
        // Advance projectiles for three ticks
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 is destroyed after second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        // Verify winner id is set to 1
        assertEquals(1, arena.getWinnerId(), "Winner id should be set to 1 after destroying Tank 2");
        // Verify no projectiles remain
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after second hit and cleanup");
    }
}