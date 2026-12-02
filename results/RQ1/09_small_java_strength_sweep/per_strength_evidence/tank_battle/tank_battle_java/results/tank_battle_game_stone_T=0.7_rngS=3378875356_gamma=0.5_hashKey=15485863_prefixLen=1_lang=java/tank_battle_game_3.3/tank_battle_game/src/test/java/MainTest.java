import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Main.main(new String[]{}) is called but we cannot test it directly in a unit test environment.
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId == -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();
        assertEquals(1, arena.getTank(1).getX(), "Initial X should be 1");
        assertEquals(1, arena.getTank(1).getY(), "Initial Y should be 1");

        arena.turnRight(1); // Turn Tank 1 South
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Expected direction should be SOUTH");

        arena.moveForward(1); // Move Tank 1 forward into obstacle
        assertEquals(1, arena.getTank(1).getX(), "Expected X should be 1 (no change due to obstacle)");
        assertEquals(1, arena.getTank(1).getY(), "Expected Y should be 1 (no change due to obstacle)");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();

        // First attack
        arena.fire(1); // Tank 1 fires at Tank 2
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile fired by Tank 1");

        // Advance projectile
        arena.tick(); // Projectile moves to (2,1)
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in arena");
        assertEquals(2, arena.getProjectiles().get(0).getX(), "Expected projectile at (2,1)");

        arena.tick(); // Projectile moves to (3,1)
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in arena");
        assertEquals(3, arena.getProjectiles().get(0).getX(), "Expected projectile at (3,1)");

        arena.tick(); // Projectile hits Tank 2
        assertEquals(0, arena.getProjectiles().size(), "Expected 0 projectile in arena");
        assertEquals(1, arena.getTank(2).getHealth(), "Expected Tank 2 health reduced to 1");

        // Second attack
        arena.fire(1); // Tank 1 fires again at Tank 2
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile fired by Tank 1");

        // Advance projectile
        arena.tick(); // Projectile moves to (2,1)
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in arena");
        assertEquals(2, arena.getProjectiles().get(0).getX(), "Expected projectile at (2,1)");

        arena.tick(); // Projectile moves to (3,1)
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in arena");
        assertEquals(3, arena.getProjectiles().get(0).getX(), "Expected projectile at (3,1)");

        arena.tick(); // Projectile hits Tank 2
        assertEquals(0, arena.getProjectiles().size(), "Expected 0 projectile in arena");
        assertEquals(0, arena.getTank(2).getHealth(), "Expected Tank 2 health reduced to 0");
        assertFalse(arena.getTank(2).isAlive(), "Expected Tank 2 to be dead");

        assertEquals(1, arena.getWinnerId(), "Expected winnerId == 1");
    }
}