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
        assertEquals(2, tanks.size(), "Should have two tanks initially");
        assertTrue(tanks.stream().allMatch(Main.Tank::isAlive), "Both tanks should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Attempt to move into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at X=1 after blocked movement");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at Y=1 after blocked movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1), hits Tank 2

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health after first hit");
        assertEquals(0, projectiles.size(), "All projectiles should be removed after collision");

        // Second attack: Fire from Tank 1 to destroy Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move to (3,1)
        arena.tick(); // Move to (4,1)
        arena.tick(); // Move to (5,1), hits Tank 2 again

        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, projectiles.size(), "All projectiles should be removed after collision");
    }
}