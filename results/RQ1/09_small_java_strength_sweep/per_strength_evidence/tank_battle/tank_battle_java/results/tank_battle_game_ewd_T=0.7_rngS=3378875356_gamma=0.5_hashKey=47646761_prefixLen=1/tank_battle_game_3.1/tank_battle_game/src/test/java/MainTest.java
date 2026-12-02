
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
        // Test movement blocking by an obstacle
        Main.Arena arena = new Main.Arena();
        arena.reset();

        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should be 1 at reset");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should be 1 at reset");
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection(), "Tank 1 direction should be EAST at reset");

        arena.turnRight(1);  // Tank 1 now faces SOUTH
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 direction should be SOUTH after turning right");

        arena.moveForward(1);  // Attempt to move into obstacle at (1, 2)
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should remain 1 after attempting to move into obstacle");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile hit causing damage and determining a winner
        Main.Arena arena = new Main.Arena();
        arena.reset();

        assertEquals(2, arena.getTank(2).getHealth(), "Tank 2 health should be 2 at reset");
        assertEquals(true, arena.getTank(2).isAlive(), "Tank 2 should be alive at reset");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty at reset");
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");

        arena.fire(1);  // Fire projectile from Tank 1
        assertEquals(1, arena.getProjectiles().size(), "Projectiles list should have 1 projectile after firing from Tank 1");

        arena.tick();  // Move projectile towards Tank 2
        arena.tick();
        arena.tick();  // Projectile hits Tank 2

        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2 health should be 1 after one hit from Tank 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after projectile hits Tank 2");

        arena.fire(1);  // Fire another projectile from Tank 1
        assertEquals(1, arena.getProjectiles().size(), "Projectiles list should have 1 projectile after firing from Tank 1");

        arena.tick();  // Move projectile towards Tank 2
        arena.tick();
        arena.tick();  // Projectile hits Tank 2 again

        assertEquals(0, arena.getTank(2).getHealth(), "Tank 2 health should be 0 after two hits from Tank 1");
        assertEquals(false, arena.getTank(2).isAlive(), "Tank 2 should be destroyed after taking two hits from Tank 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after projectile hits Tank 2");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 as Tank 1 destroys Tank 2");
    }
}