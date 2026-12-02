import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        Main.main(new String[]{});
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Attempt to move into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains (1,1)
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        // First attack
        arena.fire(1); // Fire projectile from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)
        arena.tick(); // Advance projectile to (5,1) and hit Tank 2
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        // Second attack
        arena.fire(1); // Fire another projectile from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)
        arena.tick(); // Advance projectile to (5,1) and hit Tank 2 again
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}