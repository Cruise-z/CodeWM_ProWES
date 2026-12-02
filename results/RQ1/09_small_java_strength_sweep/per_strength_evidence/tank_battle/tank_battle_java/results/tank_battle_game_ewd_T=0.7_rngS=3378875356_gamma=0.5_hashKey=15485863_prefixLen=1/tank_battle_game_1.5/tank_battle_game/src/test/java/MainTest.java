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
        assertEquals(-1, winnerId, "Initial winnerId should be -1");

        // A10 = public java.util.List<Main.Tank> getTanks()
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A03 = public void reset()
        arena.reset();

        // Tank 1 at (1,1), facing EAST
        // A06 = public void turnRight(int tankId)
        arena.turnRight(1); // Tank 1 turns to SOUTH
        
        // A07 = public void moveForward(int tankId)
        arena.moveForward(1); // Attempt to move into (1,2)

        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "X position should remain 1");
        assertEquals(1, tank1.getY(), "Y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A03 = public void reset()
        arena.reset();

        // First attack: A08 = public void fire(int tankId)
        arena.fire(1); // Tank 1 fires at Tank 2
        // A09 = public void tick()
        arena.tick(); // Move projectile one step
        arena.tick(); // Move projectile one step
        arena.tick(); // Move projectile to (5,1) where Tank 2 is located

        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");

        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left");

        // Second attack: A08 = public void fire(int tankId)
        arena.fire(1); // Tank 1 fires again at Tank 2
        // A09 = public void tick()
        arena.tick(); // Move projectile one step
        arena.tick(); // Move projectile one step
        arena.tick(); // Move projectile to (5,1) where Tank 2 is located

        // A21 = public boolean isAlive()
        // A13 = public int getWinnerId()
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");

        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left");
    }
}