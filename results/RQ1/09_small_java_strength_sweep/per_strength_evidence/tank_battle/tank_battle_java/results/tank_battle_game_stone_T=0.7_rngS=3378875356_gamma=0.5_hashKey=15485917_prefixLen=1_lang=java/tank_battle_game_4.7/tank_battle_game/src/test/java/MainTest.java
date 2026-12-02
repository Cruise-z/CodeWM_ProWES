import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it constructs Arena and returns cleanly
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks);
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank);
        assertEquals(1, tank.getX()); // Position should be unchanged
        assertEquals(1, tank.getY()); // Position should be unchanged
        assertFalse(arena.isObstacle(1, 2));
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.fire(1);
        
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        Main.Tank targetTank = arena.getTank(2);
        assertNotNull(targetTank);
        assertEquals(1, targetTank.getHealth()); // Health should be reduced to 1
        
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles);
        assertEquals(0, projectiles.size()); // Projectiles should be removed after impact
        
        arena.fire(1);
        
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertFalse(targetTank.isAlive());
        assertEquals(1, arena.getWinnerId());
        
        projects = arena.getProjectiles();
        assertNotNull(projectiles);
        assertEquals(0, projectiles.size()); // Projectiles should be removed after impact
    }
}