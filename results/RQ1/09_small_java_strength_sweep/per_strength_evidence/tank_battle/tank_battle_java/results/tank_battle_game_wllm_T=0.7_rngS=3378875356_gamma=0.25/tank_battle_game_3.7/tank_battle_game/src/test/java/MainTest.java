
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and construct a fresh Arena to ensure it initializes correctly.
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Verify default state: no winner yet (-1)
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");

        // Verify default tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in default setup");

        // Verify specific properties of tanks
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, 1, Main.Direction.EAST, 2, true, "Invalid Tank 1 state");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, 1, Main.Direction.WEST, 2, true, "Invalid Tank 2 state");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 into obstacle at (1,2)
        arena.moveForward(1);

        // Verify position remained unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, 1, Main.Direction.SOUTH, 2, true, "Invalid Tank 1 state after blocked move attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First projectile attack: Tank 1 fires
        arena.fire(1);
        // Advance 3 ticks to let projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 health reduced from 2 to 1, projectile gone
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, 1, Main.Direction.WEST, 1, true, "Invalid Tank 2 state after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should have been removed after hit");

        // Second projectile attack: Tank 1 fires
        arena.fire(1);
        // Advance 3 ticks to let projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is dead and Tank 1 is declared winner, projectile gone
        assertFalse(tank2.isAlive(), "Tank 2 should have been destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should have been removed after hit");
    }

    private static void assertNotNullTank(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, boolean isAlive, String errorMessage) {
        assertNotNullTank(tank, id, x, y, direction, health, isAlive);
        assertEquals(id, tank.getId(), errorMessage);
        assertEquals(x, tank.getX(), errorMessage);
        assertEquals(y, tank.getY(), errorMessage);
        assertEquals(direction, tank.getDirection(), errorMessage);
        assertEquals(health, tank.getHealth(), errorMessage);
        assertEquals(isAlive, tank.isAlive(), errorMessage);
    }

    private static void assertNotNullTank(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, boolean isAlive) {
        assertNotNullTank(tank, id, x, y);
        assertNotNullTankAttributes(tank, direction, health, isAlive);
    }

    private static void assertNotNullTank(Main.Tank tank, int id, int x, int y) {
        assertNotNullTankAttributes(tank, id, x, y);
    }

    private static void assertNotNullTankAttributes(Main.Tank tank, int id, int x, int y) {
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
    }

    private static void assertNotNullTankAttributes(Main.Tank tank, Main.Direction direction, int health, boolean isAlive) {
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
    }

    private static void assertNotNullTankAttributes(Main.Tank tank, Main.Direction direction, int health, boolean isAlive, String errorMessage) {
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
    }

    private static void assertNotNullTankAttributes(Main.Tank tank, Main.Direction direction, int health, boolean isAlive) {
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
        assertNotNullTankAttributes(tank, id, x, y);
    }
}