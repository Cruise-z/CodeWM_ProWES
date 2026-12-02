import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test moving a tank into an obstacle
        Main.Arena arena = new Main.Arena();
        arena.reset();

        arena.turnRight(1);  // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should not be null");
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile hitting another tank and determining the winner
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick();  // Advance projectile to (2,1)
        arena.tick();  // Advance projectile to (3,1)
        arena.tick();  // Advance projectile to (4,1)
        arena.tick();  // Advance projectile to (5,1) where Tank 2 is located

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);
        arena.tick();  // Advance projectile to (2,1)
        arena.tick();  // Advance projectile to (3,1)
        arena.tick();  // Advance projectile to (4,1)
        arena.tick();  // Advance projectile to (5,1) where Tank 2 is located

        tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");

        assertEquals(1, arena.getWinnerId(), "Winner id should be 1");

        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after second hit");
    }
}