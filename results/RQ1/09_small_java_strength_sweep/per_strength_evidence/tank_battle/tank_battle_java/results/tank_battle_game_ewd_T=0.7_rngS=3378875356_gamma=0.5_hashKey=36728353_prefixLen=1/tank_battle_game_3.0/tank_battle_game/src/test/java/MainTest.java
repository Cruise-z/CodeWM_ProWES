import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    void testMainEntry() {
        // Given: Fresh arena is created in setup
        // When: We call getWinnerId and getTanks
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Then: Verify that winnerId is -1 (no winner yet) and there are 2 tanks
        assertEquals(-1, winnerId, "Winner ID should be -1 when no tank is destroyed");
        assertEquals(2, tanks.size(), "There should be 2 tanks in the default setup");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Given: Fresh arena is created in setup with Tank 1 at (1,1), facing EAST, and obstacle at (1,2)
        // When: Turn Tank 1 right and try to move forward
        arena.turnRight(1); // Facing SOUTH
        arena.moveForward(1); // Attempt to move to (1,2)

        // Then: Verify that Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "Tank 1's x coordinate should be 1 after attempting invalid move");
        assertEquals(1, tank1.getY(), "Tank 1's y coordinate should be 1 after attempting invalid move");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Given: Fresh arena is created in setup with Tank 1 at (1,1), facing EAST, and Tank 2 at (5,1), facing WEST
        // When: Fire from Tank 1 to hit Tank 2 and advance ticks to cause damage, then repeat
        arena.fire(1); // Spawn projectile at (2,1) moving RIGHT
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1), hits Tank 2

        // Then: Verify that Tank 2's health is reduced by 1 and projectile is removed
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health after being hit once");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after one hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");

        // When: Fire again from Tank 1 to destroy Tank 2 and advance ticks
        arena.fire(1); // Spawn projectile at (2,1) moving RIGHT
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1), hits Tank 2 again

        // Then: Verify that Tank 2 is destroyed and Tank 1 is declared the winner
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after two hits");
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner should be Tank 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
    }
}