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
        new Main.Main(); // Simulate calling the main method
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 at start");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have two tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Attempt to move forward into obstacle at (1, 2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Hit Tank 2 at (5,1)

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after first hit");
        assertTrue(arena.getProjectiles().isEmpty(), "Projectiles list should be empty after collision");

        // Second attack: Fire from Tank 1 to destroy Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Hit Tank 2 at (5,1)

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertTrue(arena.getProjectiles().isEmpty(), "Projectiles list should be empty after collision");
    }
}