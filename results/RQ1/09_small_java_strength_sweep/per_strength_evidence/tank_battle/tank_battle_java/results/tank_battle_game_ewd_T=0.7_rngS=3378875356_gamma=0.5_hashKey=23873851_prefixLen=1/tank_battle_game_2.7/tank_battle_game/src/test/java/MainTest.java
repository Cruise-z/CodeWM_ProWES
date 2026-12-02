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
        // A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2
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

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        // A06: arena.turnRight(1) to face SOUTH
        arena.turnRight(1);

        // A07: arena.moveForward(1) attempts to move into (1,2)
        arena.moveForward(1);

        // A11/A17/A18: arena.getTank(1).getX()/getY()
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

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        // First attack: A08: arena.fire(1); then A09: arena.tick() three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // A11/A20: arena.getTank(2).getHealth()
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        // A12: arena.getProjectiles().size()
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // A11/A21: arena.getTank(2).isAlive()
        assertFalse(tank2.isAlive());

        // A13: arena.getWinnerId()
        // A12: arena.getProjectiles().size()
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId);
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }
}