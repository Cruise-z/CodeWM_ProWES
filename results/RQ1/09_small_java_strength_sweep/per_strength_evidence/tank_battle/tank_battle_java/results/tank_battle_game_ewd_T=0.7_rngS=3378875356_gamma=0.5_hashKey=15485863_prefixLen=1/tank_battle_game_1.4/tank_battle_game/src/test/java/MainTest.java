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
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        arena = new Main.Arena();
        
        // A03 = public void reset()
        arena.reset();
        
        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        
        // A06 = public void turnRight(int tankId)
        arena.turnRight(1);
        
        // A07 = public void moveForward(int tankId)
        arena.moveForward(1);
        
        // A11 = public Main.Tank getTank(int tankId)
        Main.Tank tank = arena.getTank(1);
        
        // A17 = public int getX()
        int x = tank.getX();
        
        // A18 = public int getY()
        int y = tank.getY();
        
        assertEquals(1, x, "X coordinate should remain 1");
        assertEquals(1, y, "Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        arena = new Main.Arena();
        
        // A03 = public void reset()
        arena.reset();
        
        // First attack
        // A08 = public void fire(int tankId)
        arena.fire(1);
        
        // A09 = public void tick()
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Observe
        // A11 = public Main.Tank getTank(int tankId)
        Main.Tank tank2 = arena.getTank(2);
        
        // A20 = public int getHealth()
        int health = tank2.getHealth();
        
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        List<Main.Projectile> projectiles = arena.getProjectiles();
        
        assertEquals(1, health, "After first hit, Tank 2 health should be 1");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty");
        
        // Second attack
        // A08 = public void fire(int tankId)
        arena.fire(1);
        
        // A09 = public void tick()
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Observe
        // A11 = public Main.Tank getTank(int tankId)
        tank2 = arena.getTank(2);
        
        // A21 = public boolean isAlive()
        boolean isAlive = tank2.isAlive();
        
        // A13 = public int getWinnerId()
        int winnerId = arena.getWinnerId();
        
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        projectiles = arena.getProjectiles();
        
        assertFalse(isAlive, "After second hit, Tank 2 should not be alive");
        assertEquals(1, winnerId, "Winner id should be 1");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty");
    }
}