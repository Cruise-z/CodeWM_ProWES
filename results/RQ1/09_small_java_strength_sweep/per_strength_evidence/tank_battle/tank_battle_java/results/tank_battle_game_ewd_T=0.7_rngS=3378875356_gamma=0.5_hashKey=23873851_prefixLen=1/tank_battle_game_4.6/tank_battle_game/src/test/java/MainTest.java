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
        int winnerId = arena.getWinnerId();  // A13 gets winner id, should be -1 as no tanks have won yet

        List<Main.Tank> tanks = arena.getTanks();  // A10 gets all tanks

        // Assertions
        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertEquals(2, tanks.size(), "There should be two tanks in initial state");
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

        arena.reset();  // Reset to default initial state

        arena.turnRight(1);   // A06: turn Tank 1 right (now it will face South)
        arena.moveForward(1); // A07: try moving forward, should be stopped by the obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);   // A11

        // Assertions
        assertEquals(1, tank1.getX(), "Tank 1 should be at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should be at y=1");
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

        arena.reset();  // Reset to default initial state

        // FIRST ATTACK
        arena.fire(1);      // A08: Fire a projectile (1,1)->(2,1)->(3,1)->(4,1)->(5,1)[Hit]
        arena.tick();
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);   // A11

        // Assertions for the first hit on Tank 2
        List<Main.Projectile> projectiles = arena.getProjectiles();  // A12
        int healthTank2 = tank2.getHealth();  // A20

        assertEquals(1, healthTank2, "Tank 2 should be damaged to health==1");
        assertTrue(tank2.isAlive(), "Tank 2 should be still alive");
        assertEquals(0, projectiles.size(), "There should be no remaining active projectiles after collision");

        // SECOND ATTACK
        arena.fire(1);      // A08: Fire a projectile (1,1)->(2,1)->(3,1)->(4,1)->(5,1)[Hit]
        arena.tick();
        arena.tick();
        arena.tick();
        arena.tick();

        tank2 = arena.getTank(2);   // A11

        // Assertions for the second hit on Tank 2
        int winnerId = arena.getWinnerId();  // A13
        healthTank2 = tank2.getHealth();
        boolean isAliveTank2 = tank2.isAlive();
        projectiles = arena.getProjectiles();

        assertEquals(0, healthTank2, "Tank 2 should be damaged to health==0 and destroyed");
        assertFalse(isAliveTank2, "Tank 2 should be dead");
        assertEquals(1, winnerId, "Winner Id should be set to Tank 1 as winner");
        assertEquals(0, projectiles.size(), "There should be no remaining active projectiles after collision and Tank 2 destruction");
    }

}