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

        // No exception thrown by main
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Verify expectations:
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "There should be two tanks at reset");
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

        // Tank 1 is at (1,1), facing EAST. Turn it to face SOUTH and then move forward.
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);

        // Verify expectations:
        // - getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, tank1.getX(), "tank1's x-coordinate after attempted movement into obstacle should be unchanged");
        assertEquals(1, tank1.getY(), "tank1's y-coordinate after attempted movement into obstacle should be unchanged");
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

        // Tank 1 fires at Tank 2
        arena.fire(1);
        // Advance the tick 3 times for the projectile to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Verify expectations:
        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after collision");

        // Tank 1 fires at Tank 2 again
        arena.fire(1);
        // Advance the tick 3 times for the projectile to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        int winnerId = arena.getWinnerId();
        boolean isTank2Alive = tank2.isAlive();
        projectiles = arena.getProjectiles();

        // Verify expectations:
        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(isTank2Alive, "Tank 2 should be dead after the second hit");
        assertEquals(1, winnerId, "WinnerId should be set to Tank 1 after defeating Tank 2");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after collision");
    }
}