import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it constructs an Arena and returns without side effects
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "Default fixture should have two tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);  // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Attempt to move Tank 1 into obstacle at (1,2)

        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Tank 1 should not be null");
        assertEquals(1, tank.getX(), "X-coordinate should remain 1");
        assertEquals(1, tank.getY(), "Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertTrue(projectiles.isEmpty(), "Projectiles should be removed after hitting the tank");

        // Second attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1");

        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertTrue(projectiles.isEmpty(), "Projectiles should be removed after hitting the tank");
    }
}