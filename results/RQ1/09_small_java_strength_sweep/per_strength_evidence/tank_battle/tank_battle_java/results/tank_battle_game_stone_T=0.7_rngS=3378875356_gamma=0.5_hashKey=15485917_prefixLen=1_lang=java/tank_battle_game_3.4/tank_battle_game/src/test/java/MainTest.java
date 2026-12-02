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
        assertNotNull(tank, "Expected Tank 1 to be non-null after reset");
        assertEquals(1, tank.getX(), "Expected Tank 1 x-coordinate to be 1 after failed movement attempt");
        assertEquals(1, tank.getY(), "Expected Tank 1 y-coordinate to be 1 after failed movement attempt");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Expected Tank 2 to be non-null after reset");
        assertEquals(1, tank2.getHealth(), "Expected Tank 2 health to be 1 after one hit from Tank 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Expected non-null list of projectiles");
        assertTrue(projectiles.isEmpty(), "Expected projectiles list to be empty after tick");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Expected Tank 2 to be dead after second hit from Tank 1");

        assertEquals(1, arena.getWinnerId(), "Expected winner id to be 1 as Tank 2 was destroyed");
    }
}