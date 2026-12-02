import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class MainTest {
    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Main.main does not have any side effects that we can easily test here,
        // so we just construct a fresh Arena and check some basic properties.
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Tank 1 starts at (1,1) facing EAST.
        // Turning right makes it face SOUTH, and moving forward would attempt to move into (1,2), which is an obstacle.
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Tank 1 starts at (1,1) facing EAST and Tank 2 starts at (5,1) facing WEST.
        // Tank 1 fires and hits Tank 2 twice.

        // First hit
        arena.fire(1);
        arena.tick(); // Move the projectile to (2,1)
        arena.tick(); // Move the projectile to (3,1)
        arena.tick(); // Move the projectile to (4,1)
        arena.tick(); // Move the projectile to (5,1) where Tank 2 is
        assertEquals(1, arena.getProjectile(2).size());
        assertEquals(1, arena.getTank(2).getHealth());

        // Second hit
        arena.fire(1);
        arena.tick(); // Move the projectile to (2,1)
        arena.tick(); // Move the projectile to (3,1)
        arena.tick(); // Move the projectile to (4,1)
        arena.tick(); // Move the projectile to (5,1) where Tank 2 is
        assertEquals(0, arena.getProjectile(2).size());
        assertEquals(false, arena.getTank(2).isAlive());
        assertEquals(1, arena.getWinnerId());
    }

    @Test
    public void testInvalidTankId() {
        assertThrowsExactly(IllegalArgumentException.class, () -> arena.getTank(999));
    }

    private int getProjectileCount() {
        return arena.getProjectiles().size();
    }
}