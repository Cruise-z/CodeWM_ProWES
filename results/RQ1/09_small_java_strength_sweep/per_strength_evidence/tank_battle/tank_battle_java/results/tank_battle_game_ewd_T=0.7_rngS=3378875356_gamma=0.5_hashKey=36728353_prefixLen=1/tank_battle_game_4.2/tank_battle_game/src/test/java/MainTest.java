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
        new Main.Main();
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 1));
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 2));
    }

    @Test
    void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1); // Turn from EAST to SOUTH
        arena.moveForward(1); // Move into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains (1,1)
    }

    @Test
    void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from tank 1
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1), hits Tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Second attack: Fire from tank 1 again
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1), hits Tank 2 again

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive());
        assertTrue(arena.getWinnerId() == 1); // Tank 1 is the winner

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size()); // No remaining projectiles
    }
}