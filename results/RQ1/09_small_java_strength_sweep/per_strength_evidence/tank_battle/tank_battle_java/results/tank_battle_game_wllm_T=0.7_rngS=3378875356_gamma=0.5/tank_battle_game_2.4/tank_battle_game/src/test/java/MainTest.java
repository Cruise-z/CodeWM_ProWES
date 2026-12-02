
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A13 = public int getWinnerId()
        // A10 = public java.util.List<Main.Tank> getTanks()

        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at the start");

        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.EAST, 2);

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 2);
    }

    @Test
    void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        // A07 = public void moveForward(int tankId)
        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()

        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.SOUTH, 2, "Position should remain (1,1)");
    }

    @Test
    void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A08 = public void fire(int tankId)
        // A09 = public void tick()
        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A21 = public boolean isAlive()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        // A13 = public int getWinnerId()

        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);

        // Advance the game 3 ticks for the projectile to hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 1, "Health should be reduced to 1");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after first hit");

        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);

        // Advance the game 3 ticks for the projectile to hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 0, "Health should be reduced to 0");
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after second hit");

        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting");

        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");
    }

    private void assertNotNullTank(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health) {
        assertNotNullTank(tank, id, x, y, direction, health, "Unexpected tank properties");
    }

    private void assertNotNullTank(Main.Tank tank, int id, int x, int y, Main.Direction direction, int health, String message) {
        assertEquals(id, tank.getId(), "Incorrect tank ID. " + message);
        assertEquals(x, tank.getX(), "Incorrect tank X position. " + message);
        assertEquals(y, tank.getY(), "Incorrect tank Y position. " + message);
        assertEquals(direction, tank.getDirection(), "Incorrect tank direction. " + message);
        assertEquals(health, tank.getHealth(), "Incorrect tank health. " + message);
    }
}