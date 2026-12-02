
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

        // Main.main returns without side effects
        // A fresh Arena has winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify initial tank states
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.EAST, 2, true);

        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 2, true);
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

        // Attempt to move into obstacle at (1,2)
        arena.moveForward(1);

        // Position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertNotNullTank(tank1, 1, 1, Main.Direction.SOUTH, 2, true);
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

        // Advance projectile three ticks to collide with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // After first hit: Tank 2 health == 1; projectiles size == 0
        Main.Tank tank2 = arena.getTank(2);
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 1, true);
        assertEquals(0, arena.getProjectiles().size());

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);

        // Advance projectile three ticks to collide with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0
        assertNotNullTank(tank2, 2, 5, Main.Direction.WEST, 0, false);
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }

    private static void assertNotNullTank(Main.Tank tank, int id, int x, Main.Direction direction, int health, boolean isAlive) {
        assertEquals(id, tank.getId());
        assertEquals(x, tank.getX());
        assertEquals(direction, tank.getDirection());
        assertEquals(health, tank.getHealth());
        assertEquals(isAlive, tank.isAlive());
    }
}