
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        new Main(new String[]{});
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Attempt to move into (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains unchanged
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        arena.fire(1); // Fire from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)
        arena.tick(); // Advance projectile to (5,1), hits Tank 2
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth()); // Tank 2 health reduced to 1
        assertEquals(0, arena.getProjectiles().size()); // Projectile removed

        arena.fire(1); // Fire again from Tank 1
        arena.tick(); // Advance projectile to (2,1)
        arena.tick(); // Advance projectile to (3,1)
        arena.tick(); // Advance projectile to (4,1)
        arena.tick(); // Advance projectile to (5,1), hits Tank 2 again
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive()); // Tank 2 is destroyed
        assertEquals(1, arena.getWinnerId()); // Tank 1 is the winner
        assertEquals(0, arena.getProjectiles().size()); // Projectile removed
    }
}