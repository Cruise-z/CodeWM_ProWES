import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state before each test
    }

    @Test
    void testMainEntry() {
        // Given the setup, calling Main.main should not throw exceptions and should initialize the arena properly
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            throw new AssertionError("Main.main should not throw exceptions", e);
        }

        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");

        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should be 2 tanks in the default setup");
        assertTrue(tanks.stream().allMatch(Main.Tank::isAlive), "Both tanks should be alive initially");
    }

    @Test
    void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 into the obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain at 1 after attempting to move into obstacle");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain at 1 after attempting to move into obstacle");
    }

    @Test
    void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        arena.fire(1); // Tank 1 fires a projectile in front
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1), hits Tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1 after the first hit");
        assertFalse(tank2.isAlive(), "Tank 2 should be not alive after the second hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision or going out of bounds");

        arena.fire(1); // Tank 1 fires a projectile in front
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1), hits Tank 2

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be not alive after the second hit");
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner should be Tank 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision or going out of bounds");
    }
}