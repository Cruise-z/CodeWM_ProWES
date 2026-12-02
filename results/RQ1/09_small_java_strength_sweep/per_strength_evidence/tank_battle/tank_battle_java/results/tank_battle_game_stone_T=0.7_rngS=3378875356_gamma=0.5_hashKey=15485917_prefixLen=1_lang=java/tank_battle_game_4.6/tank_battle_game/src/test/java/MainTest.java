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
        assertEquals(1, tank.getX());
        assertEquals(1, tank.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // First attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2);
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles);
        assertEquals(0, projectiles.size());

        // Second attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        List<Main.Projectile> remainingProjectiles = arena.getProjectiles();
        assertNotNull(remainingProjectiles);
        assertEquals(0, remainingProjectiles.size());
    }
}