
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

        arena.turnRight(1);  // Tank 1 now facing SOUTH (1, 1)
        arena.moveForward(1);  // Move forward to (1, 2)

        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should still be 1 after attempting to move into obstacle");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should still be 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile hit and determine the winner
        Main.Arena arena = new Main.Arena();
        arena.reset();

        assertEquals(2, arena.getTank(2).getHealth(), "Tank 2 health should be 2 at reset");
        assertEquals(1, arena.getTank(1).getHealth(), "Tank 1 health should be 2 at reset");
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty at reset");

        arena.fire(1);  // Tank 1 fires a projectile towards Tank 2
        arena.tick();  // Move projectile to (2, 1)
        arena.tick();  // Move projectile to (3, 1)
        arena.tick();  // Move projectile to (4, 1)
        arena.tick();  // Move projectile to (5, 1), hits Tank 2

        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2 health should be 1 after being hit once");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after hitting Tank 2");

        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();  // Move projectile to (2, 1)
        arena.tick();  // Move projectile to (3, 1)
        arena.tick();  // Move projectile to (4, 1)
        arena.tick();  // Move projectile to (5, 1), hits Tank 2 again

        assertEquals(false, arena.getTank(2).isAlive(), "Tank 2 should be destroyed after being hit twice");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 as Tank 2 is destroyed");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after hitting Tank 2");
    }
}