import static org.junit.jupiter.api.Assertions.assertEquals;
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
        // No exception is thrown by main
        Main.main(new String[]{});
        // New arena is created
        arena = new Main.Arena();
        // Initial winnerId should be -1
        assertEquals(-1, arena.getWinnerId());
        // There should be 2 tanks initially
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset arena to default state
        arena.reset();
        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);
        // Move Tank 1 forward, which should be blocked by obstacle at (1, 2)
        arena.moveForward(1);
        // Check that Tank 1's position remains (1, 1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena to default state
        arena.reset();

        // First attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2, 1)
        arena.tick(); // Move projectile to (3, 1)
        arena.tick(); // Move projectile to (4, 1)
        arena.tick(); // Move projectile to (5, 1), hits Tank 2

        // Check that Tank 2's health is reduced to 1 and no projectiles remain
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty());

        // Second attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2, 1)
        arena.tick(); // Move projectile to (3, 1)
        arena.tick(); // Move projectile to (4, 1)
        arena.tick(); // Move projectile to (5, 1), hits Tank 2

        // Check that Tank 2 is destroyed and Tank 1 is the winner
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertTrue(projectiles.isEmpty());
    }
}