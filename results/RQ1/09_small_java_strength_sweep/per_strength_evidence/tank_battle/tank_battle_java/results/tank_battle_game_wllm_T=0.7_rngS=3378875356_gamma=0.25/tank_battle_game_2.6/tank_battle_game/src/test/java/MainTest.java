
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
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(2, tank1.getHealth());
        assertTrue(tank1.isAlive());

        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(2, tank2.getHealth());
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

        // Tank 1 starts at (1,1) facing EAST, obstacles at (1,2)
        // Turn Tank 1 to face SOUTH then move forward
        arena.turnRight(1); // Now facing SOUTH
        arena.moveForward(1); // Attempt to move into (1,2)

        // Position remains (1,1)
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

        // Tank 1 at (1,1), Tank 2 at (5,1)
        // Fire from Tank 1 towards Tank 2
        arena.fire(1); // Projectile at (2,1)
        arena.tick(); // Projectile at (3,1)
        arena.tick(); // Projectile at (4,1)
        arena.tick(); // Projectile at (5,1) hits Tank 2, reduces health to 1

        // Check Tank 2 health
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        // Check projectiles list empty
        assertEquals(0, arena.getProjectiles().size());

        // Second hit from Tank 1 to destroy Tank 2
        arena.fire(1); // Projectile at (2,1)
        arena.tick(); // Projectile at (3,1)
        arena.tick(); // Projectile at (4,1)
        arena.tick(); // Projectile at (5,1) hits Tank 2, reduces health to 0

        // Check Tank 2 is dead
        assertFalse(tank2.isAlive());
        // Check Tank 1 is the winner
        assertEquals(1, arena.getWinnerId());
        // Check projectiles list empty
        assertEquals(0, arena.getProjectiles().size());
    }
}