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
        arena.turnRight(1);  // Tank 1 turns SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move forward into (1,2) obstacle
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Expected tank 1 to be non-null after move attempt");
        assertEquals(1, tank.getX(), "Expected Tank 1 x-coordinate to remain 1 after blocked move");
        assertEquals(1, tank.getY(), "Expected Tank 1 y-coordinate to remain 1 after blocked move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.fire(1);  // Tank 1 fires a projectile towards Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Expected tank 2 to be non-null after projectile hits");
        assertEquals(1, tank2.getHealth(), "Expected Tank 2 health to be 1 after being hit once");

        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        assertFalse(tank2.isAlive(), "Expected Tank 2 to be destroyed after being hit twice");
        assertEquals(1, arena.getWinnerId(), "Expected Tank 1 to be the winner after destroying Tank 2");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Expected non-null list of projectiles");
        assertTrue(projectiles.isEmpty(), "Expected no remaining projectiles after both hits resolved");
    }
}