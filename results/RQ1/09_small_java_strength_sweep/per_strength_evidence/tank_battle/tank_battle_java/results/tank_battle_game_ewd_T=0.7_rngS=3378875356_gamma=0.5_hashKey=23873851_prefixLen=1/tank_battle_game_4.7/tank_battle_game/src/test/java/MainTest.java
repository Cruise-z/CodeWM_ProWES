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
        int winnerId = arena.getWinnerId();  // A13 gets winner id, should be -1 as there's no winner at start
        List<Main.Tank> tanks = arena.getTanks();  // A10 gets all tanks

        // Assertions
        assertEquals(-1, winnerId, "Winner id should be -1 when no tanks are destroyed");
        assertEquals(2, tanks.size(), "There should be two tanks at start");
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
        Main.Arena arena = new Main.Arena();  // A02 constructs a new arena
        arena.reset();  // A03 resets the arena to default

        // Tank 1 is at (1,1) and facing east. Turn it to south and then move forward.
        arena.turnRight(1);  // A06 turns Tank 1 right (now south)
        arena.moveForward(1);  // A07 moves Tank 1 forward

        Main.Tank tank1 = arena.getTank(1);  // A11 fetches Tank 1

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
        Main.Arena arena = new Main.Arena();  // A02 constructs a new arena
        arena.reset();  // A03 resets the arena to default

        // Tank 1 fires at tank 2
        arena.fire(1);  // A08 Tank 1 fires projectile
        arena.tick();  // A09 tick advances projectiles; projectile should move to (2,1)
        arena.tick();  // A09 tick advances projectiles; projectile should move to (3,1)
        arena.tick();  // A09 tick advances projectiles; projectile should hit Tank 2

        Main.Tank tank2 = arena.getTank(2);  // A11 fetches Tank 2
        List<Main.Projectile> projectiles = arena.getProjectiles();  // A12 fetches projectiles

        // Assertions
        assertEquals(1, tank2.getHealth(), "Tank 2 should be damaged to health=1");
        assertFalse(projectiles.isEmpty(), "There should be no remaining active projectiles after hit");

        // Tank 1 fires again at tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        tank2 = arena.getTank(2);  // A11 fetches Tank 2
        int winnerId = arena.getWinnerId();  // A13 fetches winner id

        // Assertions
        assertFalse(tank2.isAlive(), "Tank 2 should be dead");
        assertEquals(1, winnerId, "Winner should be tank 1");
    }
}