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

        // getWinnerId() returns -1
        assertEquals(-1, winnerId);

        // getTanks().size() returns 2
        assertEquals(2, tanks.size());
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

        // Tank 1 at (1,1), facing EAST. Turn RIGHT to face SOUTH
        arena.turnRight(1);

        // Attempt to move forward into obstacle at (1,2)
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);

        // getX() == 1, getY() == 1 (unchanged)
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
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
        // Advance projectile three ticks to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // After first hit: Tank 2 health == 1; projectiles size == 0
        assertEquals(1, tank2.getHealth());
        assertEquals(0, projectiles.size());

        // Tank 1 fires again at Tank 2
        arena.fire(1);
        // Advance projectile three ticks to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();

        // After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, projectiles.size());
    }
}