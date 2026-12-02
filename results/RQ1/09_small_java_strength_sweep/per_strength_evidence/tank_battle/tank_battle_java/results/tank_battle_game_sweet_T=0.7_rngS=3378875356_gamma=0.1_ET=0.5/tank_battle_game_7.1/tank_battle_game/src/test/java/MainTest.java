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
        // Construct a fresh Arena via new Main.Arena() to simulate Main.main returning
        assertNotNull(arena);
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        assertNotNull(arena);
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Actions:
        arena.turnRight(1); // Turn Tank 1 south
        arena.moveForward(1); // Attempt to move into (1,2) which is an obstacle

        // Verify:
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        assertNotNull(arena);
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Actions:
        arena.fire(1); // Fire one projectile at Tank 2
        arena.tick(); // Progress time twice; this should put a projectile on top of Tank 2
        arena.tick();
        arena.tick();

        // Verify:
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Actions:
        arena.fire(1); // Fire one projectile at Tank 2 again
        arena.tick(); // Progress time twice; this should put a projectile on top of Tank 2 again
        arena.tick();
        arena.tick();

        // Verify:
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }

    private void assertNotNull(Main.Arena arena) {
        assertTrue(arena != null, "Arena must not be null");
    }
}