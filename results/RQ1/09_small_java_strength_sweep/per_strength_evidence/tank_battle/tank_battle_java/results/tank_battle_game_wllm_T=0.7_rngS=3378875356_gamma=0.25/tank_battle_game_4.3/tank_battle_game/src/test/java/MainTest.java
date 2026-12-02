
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

        // Main.main returns without side effects.
        // A fresh Arena should have winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify default tank positions, directions, and health
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        // Verify tank 1 details
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(2, tank1.getHealth());
        assertTrue(tank1.isAlive());

        // Verify tank 2 details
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

        // Turn Tank 1 to face SOUTH
        // A06 = arena.turnRight(1)
        arena.turnRight(1);

        // Move Tank 1 forward
        // A07 = arena.moveForward(1)
        // Obstacle at (1,2) should block movement
        arena.moveForward(1);

        // Verify Tank 1 remains at original position (1,1)
        Main.Tank tank1 = arena.getTank(1);

        // A11/17 = tank1.getX()
        // A11/18 = tank1.getY()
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

        // Fire from Tank 1 towards Tank 2
        // A08 = arena.fire(1)
        arena.fire(1);

        // Advance projectiles three ticks
        // A09 = arena.tick(); arena.tick(); arena.tick(); 
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify one hit and projectile removal
        // A11/20 = arena.getTank(2).getHealth()
        // A12 = arena.getProjectiles().size()
        Main.Tank tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive());
        assertEquals(2, tank2.getHealth()); // Health is initially 2, one hit should reduce it to 1
        assertEquals(0, arena.getProjectiles().size()); // Projectile should have hit and been removed

        // Repeat the attack to destroy Tank 2
        // A08 = arena.fire(1)
        arena.fire(1);

        // Advance another tick
        // A09 = arena.tick(); arena.tick(); arena.tick(); 
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify second hit destroys Tank 2
        // A11/20 = arena.getTank(2).getHealth()
        // A11/21 = arena.getTank(2).isAlive()
        // A12 = arena.getProjectiles().size()
        // A13 = arena.getWinnerId();
        assertFalse(tank2.isAlive());
        assertEquals(0, tank2.getHealth()); // Health should drop to 0 and tank should be marked as dead
        assertEquals(0, arena.getProjectiles().size()); // Projectile should have hit and been removed again
        assertEquals(1, arena.getWinnerId()); // Tank 1 is declared as the winner
    }
}