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
        arena.reset(); // Ensure a fresh state for each test
    }

    @Test
    public void testMainEntry() {
        // Main.main is called here, but it does not have side effects in terms of testing observable results
        Main.main(new String[]{});

        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have 2 tanks initially");
        assertTrue(arena.getTank(1).isAlive(), "Tank 1 should be alive initially");
        assertTrue(arena.getTank(2).isAlive(), "Tank 2 should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 to face SOUTH
        arena.turnRight(1); // Turn Tank 1 from EAST to SOUTH
        arena.moveForward(1); // Attempt to move Tank 1 into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain at 1");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // First attack: Fire from Tank 1 towards Tank 2 and advance the ticks
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Advance to (3,1)
        arena.tick(); // Advance to (4,1)
        arena.tick(); // Advance to (5,1) and hit Tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after the collision");

        // Second attack: Fire from Tank 1 again towards Tank 2 and advance the ticks
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Advance to (3,1)
        arena.tick(); // Advance to (4,1)
        arena.tick(); // Advance to (5,1) and destroy Tank 2

        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after the second collision");
    }
}