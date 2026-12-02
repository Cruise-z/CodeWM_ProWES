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
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 1), "Should have Tank 1");
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 2), "Should have Tank 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Try to move Tank 1 into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain 1 after blocked movement");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain 1 after blocked movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.fire(1); // Fire from Tank 1
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1 after one projectile hit");

        arena.projectiles.clear(); // Clear previous projectiles

        arena.fire(1); // Fire another projectile from Tank 1
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hitting Tank 2

        assertFalse(tank2.isAlive(), "Tank 2 should be dead after two projectile hits");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after Tank 2 is destroyed");
        assertTrue(arena.getProjectiles().isEmpty(), "All projectiles should be removed after collision");
    }
}