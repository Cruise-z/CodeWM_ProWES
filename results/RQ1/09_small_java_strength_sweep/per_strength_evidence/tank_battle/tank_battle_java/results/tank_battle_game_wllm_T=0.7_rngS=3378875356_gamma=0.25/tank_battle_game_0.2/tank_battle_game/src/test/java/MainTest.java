import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test Main.main entry point
        Main.main(new String[]{});
        assertNotNull(arena);
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test movement blocked by obstacle
        arena.turnRight(1); // Turn Tank 1 from EAST to SOUTH
        arena.moveForward(1); // Attempt to move into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile hits and determines a winner
        arena.fire(1); // Tank 1 fires projectile at Tank 2
        arena.tick(); // Advance projectile one cell towards Tank 2
        arena.tick(); // Advance projectile one more cell towards Tank 2
        arena.tick(); // Projectile hits Tank 2, reducing health by 1

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        arena.fire(1); // Tank 1 fires another projectile at Tank 2
        arena.tick(); // Advance projectile one cell towards Tank 2
        arena.tick(); // Advance projectile one more cell towards Tank 2
        arena.tick(); // Projectile hits Tank 2, reducing health to 0

        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }
}