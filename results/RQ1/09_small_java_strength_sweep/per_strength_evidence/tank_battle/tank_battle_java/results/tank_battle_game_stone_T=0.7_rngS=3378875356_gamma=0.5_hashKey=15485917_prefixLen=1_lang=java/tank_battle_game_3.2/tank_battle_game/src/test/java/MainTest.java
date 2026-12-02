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
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);  // Tank 1 turns SOUTH from EAST
        arena.moveForward(1);  // Tank 1 attempts to move forward into obstacle at (1, 2)

        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX());  // Position should remain (1, 1)
        assertEquals(1, tank.getY());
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
        assertEquals(1, tank2.getHealth());  // Health should be reduced to 1
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());  // No remaining projectiles

        // Second attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertFalse(tank2.isAlive());  // Tank 2 is now destroyed
        assertEquals(1, arena.getWinnerId());  // Tank 1 is the winner
        assertEquals(0, arena.getProjectiles().size());  // No remaining projectiles
    }
}