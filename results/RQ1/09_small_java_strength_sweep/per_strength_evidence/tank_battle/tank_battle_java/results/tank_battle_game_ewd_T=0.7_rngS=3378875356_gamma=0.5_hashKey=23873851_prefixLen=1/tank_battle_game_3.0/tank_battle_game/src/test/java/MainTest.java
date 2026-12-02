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

        // No exception thrown by main.
        // A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify the default tanks' positions and directions.
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertTrue(tank1.isAlive());

        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertTrue(tank2.isAlive());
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

        // Turning Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        // Attempt to move forward into obstacle at (1,2)
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        // Position remains (1,1)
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

        // First attack: Fire a projectile from Tank 1 and advance ticks
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        // After first hit, Tank 2 health should be reduced to 1 and no projectiles should remain
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Second attack: Fire a projectile from Tank 1 and advance ticks
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // After second hit, Tank 2 should be dead and Tank 1 should be the winner with no projectiles remaining
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }
}