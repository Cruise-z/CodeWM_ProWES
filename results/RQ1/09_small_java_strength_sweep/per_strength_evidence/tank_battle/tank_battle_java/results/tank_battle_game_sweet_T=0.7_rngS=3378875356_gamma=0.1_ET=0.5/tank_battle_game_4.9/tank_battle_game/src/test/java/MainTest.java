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
        // Reset fixture: Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward
        arena.moveForward(1);

        // Verify position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset fixture: Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        arena.reset();

        // First attack: Tank 1 fires a projectile at Tank 2
        arena.fire(1);
        // Advance the projectile three times to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health == 1 after first hit and projectiles list is empty
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack: Tank 1 fires a projectile at Tank 2
        arena.fire(1);
        // Advance the projectile three times to hit Tank 2 again
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 isAlive == false, winnerId == 1, and projectiles list is empty
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}