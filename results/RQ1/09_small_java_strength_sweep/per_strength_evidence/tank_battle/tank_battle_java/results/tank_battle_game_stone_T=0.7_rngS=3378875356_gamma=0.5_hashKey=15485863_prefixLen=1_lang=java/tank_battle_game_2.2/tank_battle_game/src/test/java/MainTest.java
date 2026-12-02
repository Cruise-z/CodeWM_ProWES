import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02
        arena = new Main.Arena();
        
        // A13 = public int getWinnerId()
        int winnerId = arena.getWinnerId();
        
        // A10 = public java.util.List<Main.Tank> getTanks()
        List<Main.Tank> tanks = arena.getTanks();

        // Expected:
        // No exception thrown by main (implicitly covered by successful method invocation)
        assertEquals(-1, winnerId, "Winner ID should be -1 at the start of the game.");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at the start of the game.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        arena.reset();

        // A06 = public void turnRight(int tankId)
        arena.turnRight(1);

        // A07 = public void moveForward(int tankId)
        arena.moveForward(1);

        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()
        Main.Tank tank1 = arena.getTank(1);
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();

        // Expected:
        assertEquals(1, tank1X, "Tank 1 should not move in the X direction.");
        assertEquals(1, tank1Y, "Tank 1 should not move in the Y direction.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        arena.reset();

        // First attack:
        // A08 = public void fire(int tankId)
        arena.fire(1);

        // A09 = public void tick()
        arena.tick();
        arena.tick();
        arena.tick();

        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        Main.Tank tank2 = arena.getTank(2);
        int tank2Health = tank2.getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected:
        assertEquals(1, tank2Health, "After first hit, Tank 2 health should be 1.");
        assertEquals(0, projectiles.size(), "All projectiles should be removed.");

        // Second attack:
        // A08 = public void fire(int tankId)
        arena.fire(1);

        // A09 = public void tick()
        arena.tick();
        arena.tick();
        arena.tick();

        // A11 = public Main.Tank getTank(int tankId)
        // A21 = public boolean isAlive()
        // A13 = public int getWinnerId()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        tank2 = arena.getTank(2);
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        // Expected:
        assertTrue(!tank2IsAlive, "After second hit, Tank 2 should be destroyed.");
        assertEquals(1, winnerId, "Tank 1 should be the winner.");
        assertEquals(0, projectiles.size(), "All projectiles should be removed.");
    }
}