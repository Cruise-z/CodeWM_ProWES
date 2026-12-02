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
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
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
        arena.turnRight(1); // Tank 1 now facing SOUTH
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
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

        // First attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Second attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }
}