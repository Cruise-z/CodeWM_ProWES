import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class MainTest {
    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        this.arena = new Main.Arena();
        this.arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02.
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId == -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Tank 1 at (1,1), facing EAST. Turn RIGHT to face SOUTH, move FORWARD, expect (1,1)
        arena.turnRight(1); // A06
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Expected Tank 1 direction SOUTH");

        arena.moveForward(1); // A07
        assertEquals(1, arena.getTank(1).getX(), "Expected Tank 1 X-coordinate unchanged at 1");
        assertEquals(1, arena.getTank(1).getY(), "Expected Tank 1 Y-coordinate unchanged at 1");

        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Expected Tank 1 direction still SOUTH after failed move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Initial state: Tank 1 at (1,1) firing projectile towards Tank 2 at (5,1)
        arena.fire(1); // A08

        // Advance projectile to (2,1)
        arena.tick(); // A09
        assertEquals(1, arena.getProjectileListSize(), "Expected 1 projectile in the arena");
        assertEquals(2, arena.getProjectileX(0), "Expected projectile at x = 2");
        assertEquals(1, arena.getProjectileY(0), "Expected projectile at y = 1");

        // Advance projectile to (3,1)
        arena.tick(); // A09
        assertEquals(1, arena.getProjectileListSize(), "Expected 1 projectile in the arena");
        assertEquals(3, arena.getProjectileX(0), "Expected projectile at x = 3");
        assertEquals(1, arena.getProjectileY(0), "Expected projectile at y = 1");

        // Advance projectile to (4,1)
        arena.tick(); // A09
        assertEquals(1, arena.getProjectileListSize(), "Expected 1 projectile in the arena");
        assertEquals(4, arena.getProjectileX(0), "Expected projectile at x = 4");
        assertEquals(1, arena.getProjectileY(0), "Expected projectile at y = 1");

        // Advance projectile to (5,1) where it collides with Tank 2
        arena.tick(); // A09
        assertEquals(0, arena.getProjectileListSize(), "Expected projectile removed on collision");

        assertEquals(1, arena.getTankHealth(2), "Expected Tank 2 health reduced to 1");

        // Second attack: Fire again from Tank 1 towards Tank 2
        arena.fire(1); // A08

        // Advance projectile to (2,1)
        arena.tick(); // A09
        assertEquals(1, arena.getProjectileListSize(), "Expected 1 projectile in the arena");
        assertEquals(2, arena.getProjectileX(0), "Expected projectile at x = 2");
        assertEquals(1, arena.getProjectileY(0), "Expected projectile at y = 1");

        // Advance projectile to (3,1)
        arena.tick(); // A09
        assertEquals(1, arena.getProjectileListSize(), "Expected 1 projectile in the arena");
        assertEquals(3, arena.getProjectileX(0), "Expected projectile at x = 3");
        assertEquals(1, arena.getProjectileY(0), "Expected projectile at y = 1");

        // Advance projectile to (4,1)
        arena.tick(); // A09
        assertEquals(1, arena.getProjectileListSize(), "Expected 1 projectile in the arena");
        assertEquals(4, arena.getProjectileX(0), "Expected projectile at x = 4");
        assertEquals(1, arena.getProjectileY(0), "Expected projectile at y = 1");

        // Advance projectile to (5,1) where it collides with Tank 2
        arena.tick(); // A09
        assertEquals(0, arena.getProjectileListSize(), "Expected projectile removed on collision");

        assertEquals(0, arena.getTankHealth(2), "Expected Tank 2 health reduced to 0");
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId == -1 before Tank 2 destruction");

        assertEquals(false, arena.getTankIsAlive(2), "Expected Tank 2 destroyed");
        assertEquals(1, arena.getWinnerId(), "Expected winnerId == 1 after Tank 2 destruction");
    }

    // Utility methods to facilitate testing access

    private int getProjectileListSize() {
        return arena.getProjectiles().size();
    }

    private int getProjectileX(int index) {
        return arena.getProjectiles().get(index).getX();
    }

    private int getProjectileY(int index) {
        return arena.getProjectiles().get(index).getY();
    }

    private int getTankHealth(int tankId) {
        return arena.getTank(tankId).getHealth();
    }

    private boolean getTankIsAlive(int tankId) {
        return arena.getTank(tankId).isAlive();
    }

    // Negative tests to ensure exceptions are handled correctly

    @Test
    public void testGetTankWithInvalidId() {
        assertThrowsExactly(IllegalArgumentException.class, () -> arena.getTank(3));
        assertThrowsExactly(IllegalArgumentException.class, () -> arena.getTank(-1));
        assertThrowsExactly(IllegalArgumentException.class, () -> arena.getTank(0));
        assertThrowsExactly(IllegalArgumentException.class, () -> arena.getTank(Integer.MAX_VALUE));
        assertThrowsExactly(IllegalArgumentException.class, () -> arena.getTank(Integer.MIN_VALUE));
    }
}