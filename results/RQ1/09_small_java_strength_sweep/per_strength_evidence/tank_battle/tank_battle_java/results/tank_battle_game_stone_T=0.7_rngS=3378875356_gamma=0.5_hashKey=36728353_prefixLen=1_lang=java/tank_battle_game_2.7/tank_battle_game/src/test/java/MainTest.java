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
        assertNotNull(tank1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains (1,1)
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        // First attack: Fire from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(1, tank2.getHealth());

        assertTrue(arena.getProjectiles().isEmpty());

        // Second attack: Fire from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) where Tank 2 resides

        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertTrue(arena.getProjectiles().isEmpty());
    }
}