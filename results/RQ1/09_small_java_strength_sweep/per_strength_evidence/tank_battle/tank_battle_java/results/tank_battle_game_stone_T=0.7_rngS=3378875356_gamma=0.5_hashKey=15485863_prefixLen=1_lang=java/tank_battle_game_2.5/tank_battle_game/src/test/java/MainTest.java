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
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId to be -1 at reset");

        // A10 = public java.util.List<Main.Tank> getTanks()
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        arena.turnRight(1); // Tank 1 turns South

        // A07 = public void moveForward(int tankId)
        arena.moveForward(1); // Tank 1 attempts to move into (1,2)

        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Expected Tank 1 x-coordinate to be 1 after attempted move");
        assertEquals(1, tank1.getY(), "Expected Tank 1 y-coordinate to be 1 after attempted move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // First attack: A08 = public void fire(int tankId)
        arena.fire(1); // Tank 1 fires at Tank 2

        // A09 = public void tick()
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) where Tank 2 is

        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Expected Tank 2 health to be 1 after first hit");

        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        assertEquals(0, arena.getProjectiles().size(), "Expected projectiles list to be empty after first hit");

        // Second attack: A08 = public void fire(int tankId)
        arena.fire(1); // Tank 1 fires again at Tank 2

        // A09 = public void tick()
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) where Tank 2 is

        // A11 = public Main.Tank getTank(int tankId)
        // A21 = public boolean isAlive()
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Expected Tank 2 to be not alive after second hit");

        // A13 = public int getWinnerId()
        assertEquals(1, arena.getWinnerId(), "Expected winnerId to be 1 after destroying Tank 2");

        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        assertEquals(0, arena.getProjectiles().size(), "Expected projectiles list to be empty after second hit");
    }
}