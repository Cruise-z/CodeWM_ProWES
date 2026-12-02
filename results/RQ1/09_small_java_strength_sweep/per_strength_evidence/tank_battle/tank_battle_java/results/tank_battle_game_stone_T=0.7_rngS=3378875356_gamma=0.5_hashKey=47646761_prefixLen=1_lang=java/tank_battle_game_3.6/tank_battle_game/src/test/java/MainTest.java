import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        Main.main(new String[]{});
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        // Verify initial winnerId is -1
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");
        // Verify two tanks are present
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Number of tanks should be 2");
        assertEquals(1, tanks.get(0).getId(), "Tank 1 id should be 1");
        assertEquals(2, tanks.get(1).getId(), "Tank 2 id should be 2");
        assertEquals(2, tanks.get(0).getHealth(), "Tank 1 health should be 2");
        assertEquals(2, tanks.get(1).getHealth(), "Tank 2 health should be 2");
        assertEquals(Main.Direction.EAST, tanks.get(0).getDirection(), "Tank 1 direction should be EAST");
        assertEquals(Main.Direction.WEST, tanks.get(1).getDirection(), "Tank 2 direction should be WEST");
        assertEquals(1, tanks.get(0).getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tanks.get(0).getY(), "Tank 1 y-coordinate should be 1");
        assertEquals(5, tanks.get(1).getX(), "Tank 2 x-coordinate should be 5");
        assertEquals(1, tanks.get(1).getY(), "Tank 2 y-coordinate should be 1");
        assertEquals(0, arena.getProjectiles().size(), "Number of projectiles should be 0");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create and reset arena
        Main.Arena arena = new Main.Arena();
        arena.reset();
        // Move tank 1 to face south and attempt to move into an obstacle
        arena.turnRight(1);
        arena.moveForward(1);
        // Verify tank 1 position remains unchanged
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should be 1");
        assertEquals(Main.Direction.SOUTH, tank.getDirection(), "Tank 1 direction should be SOUTH");
        assertEquals(0, arena.getProjectiles().size(), "Number of projectiles should be 0");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create and reset arena
        Main.Arena arena = new Main.Arena();
        arena.reset();
        // Fire projectile from tank 1 and advance ticks to hit tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        // Verify tank 2 health decreased by 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");

        // Fire projectile from tank 1 again and advance ticks to hit tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        // Verify tank 2 is destroyed and tank 1 is the winner
        assertEquals(false, tank2.isAlive(), "Tank 2 is not alive");
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be 0 after second hit");
        assertEquals(0, arena.getProjectiles().size(), "Number of projectiles should be 0");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1");

        // Verify tank 1 health and position remain unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(true, tank1.isAlive(), "Tank 1 is still alive");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should be 2");
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 direction should be EAST");
    }
}