import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state before each test
    }

    @Test
    void testMainEntry() {
        new Main.Main();
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 1));
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 2));
    }

    @Test
    void testMovementObstacleBlocking() {
        arena = new Main.Arena();
        arena.reset();

        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Try to move forward, blocked by obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains unchanged at (1,1)
    }

    @Test
    void testProjectileHitAndWinner() {
        arena = new Main.Arena();
        arena.reset();

        arena.fire(1); // Tank 1 fires a projectile at Tank 2 (projectile at (2,1))
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hits Tank 2

        Main.Tank tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive()); // Tank 2 destroyed after hit
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty());

        arena.fire(1); // Tank 1 fires a projectile at the now-dead Tank 2 (projectile at (2,1))
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), no effect as Tank 2 is already dead

        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive()); // Tank 2 remains destroyed
        projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty());

        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId); // Tank 1 is the winner
    }
}