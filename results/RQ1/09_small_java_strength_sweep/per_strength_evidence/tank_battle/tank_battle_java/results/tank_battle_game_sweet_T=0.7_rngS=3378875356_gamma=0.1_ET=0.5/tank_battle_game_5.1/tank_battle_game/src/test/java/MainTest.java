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
        arena.turnRight(1); // Turn RIGHT from EAST to SOUTH
        
        // Attempt to move Tank 1 into position (1,2) which is an obstacle
        arena.moveForward(1);
        
        // Verify position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fire two projectiles from Tank 1 targeting Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 health == 1 after first hit and projectile list is empty
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectile list should be empty after first hit and projectile moved");
        
        // Fire another projectile from Tank 1 targeting Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 health == 0 after second hit, tank is not alive, and projectile list is empty
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be reduced to 0 after second hit");
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after second hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectile list should be empty after second hit and projectile moved");
        
        // Verify winner id == 1 as Tank 1 remains alive
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 as Tank 2 is destroyed");
    }
}