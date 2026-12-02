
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
        // Construct and initialize a new Arena via new Main.Arena().
        Main.Arena testArena = new Main.Arena();
        
        // Verify that the winnerId is initially -1.
        assertEquals(-1, testArena.getWinnerId());
        
        // Verify that there are exactly 2 tanks.
        List<Main.Tank> tanks = testArena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset the arena to ensure a clean state.
        arena.reset();

        // Turn Tank 1 to face SOUTH.
        arena.turnRight(1);
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1, 2).
        arena.moveForward(1);

        // Verify that Tank 1's position remains (1, 1).
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset the arena to ensure a clean state.
        arena.reset();

        // Fire from Tank 1 towards Tank 2.
        arena.fire(1);

        // Advance the projectiles for three ticks to reach Tank 2.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2's health is reduced to 1.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        // Verify that there are no active projectiles.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Fire again from Tank 1 towards Tank 2.
        arena.fire(1);

        // Advance the projectiles for three ticks to destroy Tank 2.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that Tank 2 is now destroyed.
        assertFalse(tank2.isAlive());

        // Verify that Tank 1 is declared the winner.
        assertEquals(1, arena.getWinnerId());

        // Verify that there are no active projectiles.
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }
}