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

        assertEquals(-1, winnerId, "After constructing a fresh Arena, winnerId should be -1");
        assertEquals(2, tanks.size(), "After constructing a fresh Arena, there should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        // A07 = public void moveForward(int tankId)
        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()

        // Initial state: Tank 1 at (1,1) facing EAST. Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into the obstacle at (1,2)
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();

        assertEquals(1, tank1X, "After attempting to move into an obstacle, Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1Y, "After attempting to move into an obstacle, Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A08 = public void fire(int tankId)
        // A09 = public void tick()
        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A21 = public boolean isAlive()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        // A13 = public int getWinnerId()

        // Initial state: Tank 1 at (1,1) facing EAST. Tank 2 at (5,1) facing WEST

        // First attack: Fire projectile from Tank 1
        arena.fire(1);

        // Advance the projectile three ticks
        arena.tick();
        arena.tick();
        arena.tick();

        // Get Tank 2's health
        Main.Tank tank2 = arena.getTank(2);
        int tank2Health = tank2.getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        assertEquals(1, tank2Health, "After the first hit, Tank 2's health should be reduced to 1");
        assertTrue(projectiles.isEmpty(), "After the first hit, the projectile should be removed");

        // Second attack: Fire projectile from Tank 1
        arena.fire(1);

        // Advance the projectile three ticks
        arena.tick();
        arena.tick();
        arena.tick();

        // Get updated Tank 2's alive status
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();

        assertFalse(tank2IsAlive, "After the second hit, Tank 2 should be destroyed and not alive");
        assertEquals(1, winnerId, "After destroying Tank 2, the winnerId should be 1 (Tank 1)");
        assertTrue(projectiles.isEmpty(), "After destroying Tank 2, the projectile should be removed");
    }
}