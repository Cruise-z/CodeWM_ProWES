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
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 2, 1, Main.Direction.EAST, "First projectile at (2,1)");

        // 3 ticks
        arena.tick(); // Place projectile at (3,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 3, 1, Main.Direction.EAST, "Projectile at (3,1)");
        arena.tick(); // Place projectile at (4,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 4, 1, Main.Direction.EAST, "Projectile at (4,1)");
        arena.tick(); // Place projectile at (5,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 5, 1, Main.Direction.EAST, "Projectile at (5,1)");

        assertNotNullAndSetupProperties(arena.getTank(2), 2, 5, 1, Main.Direction.WEST, 1, "Tank 2 health reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectile removed after first hit");

        // 3 more ticks
        arena.fire(1); // Place projectile at (2,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 2, 1, Main.Direction.EAST, "Second projectile at (2,1)");
        arena.tick(); // Place projectile at (3,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 3, 1, Main.Direction.EAST, "Projectile at (3,1)");
        arena.tick(); // Place projectile at (4,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 4, 1, Main.Direction.EAST, "Projectile at (4,1)");
        arena.tick(); // Place projectile at (5,1)
        assertNotNullAndSetupPropertiesByIndex(arena.getProjectiles(), 0, 1, 5, 1, Main.Direction.EAST, "Projectile at (5,1)");

        assertNotNullAndSetupProperties(arena.getTank(2), 2, 5, 1, Main.Direction.WEST, 0, "Tank 2 health reduced to 0 after second hit");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectile removed after second hit");
    }

    private void assertNotNullAndSetupProperties(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health) {
        assertNotNullAndSetupProperties(tank, id, x, y, direction, health, null);
    }

    private void assertNotNullAndSetupProperties(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, String message) {
        assertNotNull(tank, message);
        assertEquals(id, tank.getId(), message);
        assertEquals(x, tank.getX(), message);
        assertEquals(y, tank.getY(), message);
        assertEquals(direction, tank.getDirection(), message);
        assertEquals(health, tank.getHealth(), message);
    }

    private void assertNotNullAndSetupPropertiesByIndex(List<Main.Projectile> projectiles, int index, int ownerId, int x, int y, Main.Direction direction, String message) {
        assertNotNull(projectiles, message);
        assertTrue(index >= 0 && index < projectiles.size(), "Index out of bounds for projects at " + index);
        Main.Projectile projectile = projectiles.get(index);
        assertNotNull(projectile, message);
        assertEquals(ownerId, projectile.getOwnerId(), message);
        assertEquals(x, projectile.getX(), message);
        assertEquals(y, projectile.getY(), message);
        assertEquals(direction, projectile.getDirection(), message);
    }

    private void assertNotNull(Object obj) {
        assertNotNull(obj, null);
    }

    private void assertNotNull(Object obj, String message) {
        if (obj == null) {
            throw new AssertionError(message != null ? message : "Object should not be null");
        }
    }
}