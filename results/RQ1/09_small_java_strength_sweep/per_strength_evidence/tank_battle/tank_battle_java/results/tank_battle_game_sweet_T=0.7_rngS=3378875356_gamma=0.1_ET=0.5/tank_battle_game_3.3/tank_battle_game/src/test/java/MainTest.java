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
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset the arena to ensure default fixture
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify position of Tank 1 remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset the arena to ensure default fixture
        arena.reset();

        // First attack: Tank 1 fires a projectile at Tank 2
        arena.fire(1);
        // Advance the projectile three times to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health is reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");

        // Verify no projectiles remain
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after first hit");

        // Second attack: Tank 1 fires another projectile at Tank 2
        arena.fire(1);
        // Advance the projectile three times to destroy Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed and no longer alive
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");

        // Verify winner id is set to Tank 1
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");

        // Verify no projectiles remain
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after second hit");
    }
}