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
        new Main.Main(); // Main.main is called, ensuring it constructs an Arena and returns without side effects
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 at start");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should be 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1); // Turn right from EAST to SOUTH
        arena.moveForward(1); // Try to move forward into the obstacle at (1, 2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x coordinate should remain unchanged at 1");
        assertEquals(1, tank1.getY(), "Tank 1's y coordinate should remain unchanged at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile at (2, 1)
        arena.tick(); // Move projectile to (3, 1)
        arena.tick(); // Move projectile to (4, 1)
        arena.tick(); // Move projectile to (5, 1), hitting Tank 2

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after the first hit");
        assertEquals(0, projectiles.size(), "All projectiles should be removed after collision");

        // Second attack: Fire from Tank 1 to finish off Tank 2
        arena.fire(1); // Spawn projectile at (2, 1)
        arena.tick(); // Move projectile to (3, 1)
        arena.tick(); // Move projectile to (4, 1)
        arena.tick(); // Move projectile to (5, 1), hitting Tank 2 again

        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");
        assertTrue(arena.getWinnerId() == 1, "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, projectiles.size(), "All projectiles should be removed after collision");
    }
}