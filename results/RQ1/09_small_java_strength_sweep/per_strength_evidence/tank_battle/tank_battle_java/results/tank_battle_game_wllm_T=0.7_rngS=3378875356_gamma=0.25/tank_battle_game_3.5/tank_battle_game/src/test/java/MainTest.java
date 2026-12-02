
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and construct a fresh Arena to ensure it initializes correctly
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Verify default state: no winner yet (-1)
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");

        // Verify default tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in default setup");

        // Verify specific tanks
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankAttributes(tank1, 1, 1, 1, Main.Direction.EAST, 2);

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTankAttributes(tank2, 2, 5, 1, Main.Direction.WEST, 2);

        // Verify no projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "There should be no projectiles at the start of the game");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward
        arena.moveForward(1);

        // Verify Tank 1 remains in its initial position at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTankAttributes(tank1, 1, 1, 1, Main.Direction.SOUTH, 2);
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance 3 ticks to let projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health reduced from 2 to 1 after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTankAttributes(tank2, 2, 5, 1, Main.Direction.WEST, 1);

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "There should be no active projectiles after first hit");

        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);

        // Advance 3 more ticks to let projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is dead and Tank 1 is declared as the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be dead");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");

        // Verify no active projectiles
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "There should be no active projectiles after second hit and win");
    }

    private void assertNotNullTankAttributes(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health) {
        assertNotNullTankAttributes(tank, id, x, y, direction);
        assertEquals(health, tank.getHealth(), "Tank health mismatch");
        assertTrue(tank.isAlive(), "Tank is unexpectedly dead");
    }

    private void assertNotNullTankAttributes(Main.Tank tank, int id, int x, int y, Main.Direction direction) {
        assertNotNullTankAttributes(tank, id, x, y);
        assertEquals(direction, tank.getDirection(), "Tank direction mismatch");
    }

    private void assertNotNullTankAttributes(Main.Tank tank, int id, int x, int y) {
        assertNotNullTankAttributes(tank, id);
        assertEquals(x, tank.getX(), "Tank x-coordinate mismatch");
        assertEquals(y, tank.getY(), "Tank y-coordinate mismatch");
    }

    private void assertNotNullTankAttributes(Main.Tank tank, int id) {
        assertNotNullTankAttributes(tank);
        assertEquals(id, tank.getId(), "Tank ID mismatch");
    }

    private void assertNotNullTankAttributes(Main.Tank tank) {
        assertNotNullTankAttributes(tank, tank != null, "Tank is null");
    }

    private void assertNotNullTankAttributes(Main.Tank tank, boolean assertion, String message) {
        assertTrue(assertion, message);
    }
}