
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
        assertEquals(2, tanks.size(), "There should be exactly two tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 south and attempt to move forward, which should block due to obstacle at (1,2)
        arena.turnRight(1); // Tank 1 turns south (from east)
        arena.moveForward(1); // Attempt to move south into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after blocked move attempt");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after blocked move attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fire two hits from Tank 1 to Tank 2, causing it to lose all health and become destroyed
        arena.fire(1); // Tank 1 fires to position (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile three times to position (5,1)
        }

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should drop to 1 after first hit");

        arena.fire(1); // Tank 1 fires to position (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile three times to position (5,1)
        }

        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be declared as the winner after destroying Tank 2");
        assertTrue(arena.getProjectiles().isEmpty(), "All projectiles should be removed after colliding with Tank 2");
    }
}