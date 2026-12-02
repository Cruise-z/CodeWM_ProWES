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
        // Construct a fresh Arena via new Main.Arena() to simulate Main.main returning
        Arena freshArena = new Main.Arena();
        freshArena.reset();

        assertEquals(-1, freshArena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = freshArena.getTanks();
        assertEquals(2, tanks.size(), "Two tanks should be present initially");

        // Verify specific tanks' state
        Main.Tank tank1 = freshArena.getTank(1);
        assertNotNullAndSetupProperties(tank1, 1, 1, 1, Main.Direction.EAST, 2);

        Main.Tank tank2 = freshArena.getTank(2);
        assertNotNullAndSetupProperties(tank2, 2, 5, 1, Main.Direction.WEST, 2);
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset and rotate Tank 1 south then attempt to move (blocked by obstacle)
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 should face south");

        arena.moveForward(1);
        assertNotNullAndSetupProperties(arena.getTank(1), 1, 1, 1, Main.Direction.SOUTH, 2, "Position should remain (1,1)");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Execute projectile attacks using ticks
        arena.fire(1); // Place projectile at (2,1)
        assertNotNullAndSetupProperties(arena.getProjectiles(), 1, 2, 1, Main.Direction.EAST, "AProjectile created at (2,1)");

        // Progress 3 ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertNotNullAndSetupProperties(arena.getProjectiles(), 0, "Projectile removed post-tick3");
        assertNotNullAndSetupProperties(arena.getTank(2), 2, 5, 1, Main.Direction.WEST, 1, "Tank 2 health reduced to 1");

        // Execute projectile attacks using ticks
        arena.fire(1); // Place projectile at (2,1)
        assertNotNullAndSetupProperties(arena.getProjectiles(), 1, 2, 1, Main.Direction.EAST, "AProjectile created at (2,1)");

        // Progress 3 ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertNotNullAndSetupProperties(arena.getProjectiles(), 0, "Projectile removed post-tick3");
        assertNotNullAndSetupProperties(arena.getTank(2), 2, 5, 1, Main.Direction.WEST, 0, "Tank 2 health reduced to 0");

        assertNotNullAndSetupProperties(arena.getTank(2), 2, 5, 1, Main.Direction.WEST, false, "Tank 2 is not alive");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
    }

    private void assertNotNullAndSetupProperties(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health) {
        assertNotNullAndSetupProperties(tank, id, x, y, direction, health, null);
    }

    private void assertNotNullAndSetupProperties(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, String failMsg) {
        assertNotNull(tank, failMsg);
        assertEquals(id, tank.getId(), failMsg);
        assertEquals(x, tank.getX(), failMsg);
        assertEquals(y, tank.getY(), failMsg);
        assertEquals(direction, tank.getDirection(), failMsg);
        assertEquals(health, tank.getHealth(), failMsg);
    }

    private void assertNotNullAndSetupProperties(List<Main.Projectile> projectiles, int expectedCount) {
        assertNotNullAndSetupProperties(projectiles, expectedCount, null);
    }

    private void assertNotNullAndSetupProperties(List<Main.Projectile> projectiles, int expectedCount, String failMsg) {
        assertNotNull(projectiles, failMsg);
        assertEquals(expectedCount, projectiles.size(), failMsg);
        if (expectedCount > 0) {
            Main.Projectile projectile = projectiles.get(0);
            assertEquals(1, projectile.getOwnerId(), failMsg);
            assertEquals(Main.Direction.EAST, projectile.getDirection(), failMsg);
        }
    }

    private void assertNotNullAndSetupProperties(Main.Tank tank, int id, int x, int y, Main.Direction direction, boolean isAlive) {
        assertNotNullAndSetupProperties(tank, id, x, y, direction, isAlive ? 1 : 0, null);
        assertEquals(isAlive, tank.isAlive());
    }

    private void assertNotNull(Object obj) {
        assertNotNull(obj, null);
    }

    private void assertNotNull(Object obj, String failMsg) {
        assertNotNullBase(obj, failMsg);
    }

    private void assertNotNullBase(Object obj, String failMsg) {
        if (obj == null) {
            throw new AssertionError(failMsg);
        }
    }
}