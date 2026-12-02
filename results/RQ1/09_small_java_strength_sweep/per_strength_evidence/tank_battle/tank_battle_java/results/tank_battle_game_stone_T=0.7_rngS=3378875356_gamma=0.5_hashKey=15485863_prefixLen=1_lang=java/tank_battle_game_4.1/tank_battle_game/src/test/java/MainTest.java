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
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId to be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.reset();
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 X coordinate to be 1 at reset");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 Y coordinate to be 1 at reset");

        arena.turnRight(1); // Change direction of Tank 1 to SOUTH
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Expected Tank 1 direction to be SOUTH");

        arena.moveForward(1); // Attempt to move Tank 1 forward (into an obstacle)
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 X coordinate to be 1 after attempted obstacle movement");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 Y coordinate to be 1 after attempted obstacle movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.reset();
        assertEquals(2, arena.getTank(2).getHealth(), "Expected Tank 2 health to be 2 at reset");

        arena.fire(1); // Tank 1 fires
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in the arena");

        // Advance the projectile three ticks
        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in the arena");
        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Expected 1 projectile in the arena");
        arena.tick();

        assertEquals(1, arena.getProjectile(0).getX(), "Expected projectile to be at (1,1)");
        assertEquals(1, arena.getProjectile(0).getY(), "Expected projectile to be at (1,1)");

        assertEquals(1, arena.getTank(2).getHealth(), "Expected Tank 2 health to be 1 after first hit");

        assertEquals(0, arena.getProjectiles().size(), "Expected no remaining projectiles after collision");

        assertFalse(arena.getTank(2).isAlive(), "Expected Tank 2 to be dead");

        assertEquals(1, arena.getWinnerId(), "Expected Tank 1 to be the winner");
    }
}