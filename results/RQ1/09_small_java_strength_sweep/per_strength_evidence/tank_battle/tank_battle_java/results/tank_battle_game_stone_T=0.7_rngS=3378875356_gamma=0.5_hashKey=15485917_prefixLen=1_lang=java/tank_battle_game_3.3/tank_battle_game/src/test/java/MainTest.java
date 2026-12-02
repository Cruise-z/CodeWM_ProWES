import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it constructs Arena and returns cleanly
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId to be -1 on fresh Arena");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Expected non-null list of tanks");
        assertEquals(2, tanks.size(), "Expected exactly 2 tanks on fresh Arena");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);  // Tank 1 is now facing SOUTH
        arena.moveForward(1);
        
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Expected Tank 1 to be non-null");
        assertEquals(1, tank.getX(), "Expected Tank 1 x-coordinate to remain 1");
        assertEquals(1, tank.getY(), "Expected Tank 1 y-coordinate to remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // First attack: Tank 1 fires and moves the projectile to hit Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Expected Tank 2 to be non-null after first attack");
        assertEquals(1, tank2.getHealth(), "Expected Tank 2 health to be 1 after first attack");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Expected non-null list of projectiles");
        assertTrue(projectiles.isEmpty(), "Expected no remaining projectiles after hitting Tank 2 first time");

        // Second attack: Tank 1 fires again and moves the projectile to destroy Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertNotNull(tank2, "Expected Tank 2 to be non-null after second attack");
        assertFalse(tank2.isAlive(), "Expected Tank 2 to be dead after second attack");
        assertEquals(1, arena.getWinnerId(), "Expected winnerId to be 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Expected non-null list of projectiles");
        assertTrue(projectiles.isEmpty(), "Expected no remaining projectiles after hitting Tank 2 second time");
    }
}