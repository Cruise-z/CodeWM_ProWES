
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

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.SOUTH, 2);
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

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game state 3 ticks to hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 1);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead");
        assertTrue(arena.getProjectiles().isEmpty(), "There should be no projectiles left");

        // Fire again to ensure Tank 2 stays destroyed and check for a winner
        arena.fire(1);

        // Advance the game state 3 ticks to ensure no additional damage is applied
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertTrue(arena.getProjectiles().isEmpty(), "There should be no projectiles left");
    }

    private void assertNotNullTank(Main.Tank tank, int id, int x, Main.Direction direction, int health) {
        assertNotNull(tank, "Tank should not be null");
        assertEquals(id, tank.getId(), "Incorrect tank id");
        assertEquals(x, tank.getX(), "Incorrect tank x coordinate");
        assertEquals(direction, tank.getDirection(), "Incorrect tank direction");
        assertEquals(health, tank.getHealth(), "Incorrect tank health");
    }
}