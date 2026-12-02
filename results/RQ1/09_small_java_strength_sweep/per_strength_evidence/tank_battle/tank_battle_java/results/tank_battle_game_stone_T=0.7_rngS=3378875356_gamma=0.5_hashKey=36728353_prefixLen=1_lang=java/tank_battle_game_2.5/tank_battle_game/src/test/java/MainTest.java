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
        // No exception is thrown and main completes without side effects
        Main.main(new String[]{});

        // Check initial state of arena
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Validate Tank 1
        Main.Tank tank1 = tanks.get(0);
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(2, tank1.getHealth());
        assertTrue(tank1.isAlive());

        // Validate Tank 2
        Main.Tank tank2 = tanks.get(1);
        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(2, tank2.getHealth());
        assertTrue(tank2.isAlive());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset arena
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1); // Turn right from EAST to SOUTH
        arena.moveForward(1); // Attempt to move forward into obstacle at (1,2)

        // Check position of Tank 1
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains unchanged
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena
        arena.reset();

        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) and hit Tank 2

        // Check state after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth()); // Health reduced by 1
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty()); // No active projectiles

        // Second attack: Fire from Tank 1 to destroy Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) and hit Tank 2

        // Check state after second hit
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive()); // Tank 2 destroyed
        assertEquals(1, arena.getWinnerId()); // Tank 1 is the winner
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty()); // No active projectiles
    }
}