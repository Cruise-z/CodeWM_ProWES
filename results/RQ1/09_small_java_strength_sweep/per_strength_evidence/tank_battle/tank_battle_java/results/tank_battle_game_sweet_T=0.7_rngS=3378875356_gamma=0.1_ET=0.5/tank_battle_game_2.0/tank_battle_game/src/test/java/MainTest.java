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
        // Construct a fresh Arena via A02
        Main.Arena testArena = new Main.Arena();
        
        // Check winnerId == -1 and exactly 2 tanks
        assertEquals(-1, testArena.getWinnerId());
        assertEquals(2, testArena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset arena to default fixture
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 into obstacle at (1,2)
        arena.moveForward(1);

        // Verify position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena to default fixture
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        // Tick three times to move projectile into Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health reduced to 1, and no projectiles
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);
        // Tick three times to move projectile into Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 destroyed, winnerId == 1, and no projectiles
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}