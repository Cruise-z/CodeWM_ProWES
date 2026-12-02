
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
        assertNotNull(tanks, "Tank list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() == 2, "Each tank should have health 2 at reset");
            assertTrue(tank.isAlive(), "Each tank should be alive at reset");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn tank 1 to face SOUTH and try to move it
        arena.turnRight(1);
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");

        // Verify direction changed correctly to SOUTH
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 direction should be SOUTH");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: fire from Tank 1 and advance projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's health after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after hitting tank");

        // Second attack: fire again from Tank 1 and advance projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's state after second hit
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");

        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner id should be 1");

        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty at the end of the match");
    }
}