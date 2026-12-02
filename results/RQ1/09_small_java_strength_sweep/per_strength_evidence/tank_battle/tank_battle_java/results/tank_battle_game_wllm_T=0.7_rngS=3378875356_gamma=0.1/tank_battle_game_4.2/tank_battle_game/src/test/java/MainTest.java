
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
        // Construct and initialize a new Arena to ensure that Main.main runs without side effects.
        Main.main(new String[]{});
        
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 after construction.");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks after construction.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 from EAST to SOUTH.
        arena.turnRight(1);
        // Attempt to move Tank 1 into obstacle at (1,2).
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after blocked movement.");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after blocked movement.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fire from Tank 1 towards Tank 2.
        arena.fire(1);
        // Advance projectiles.
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit.");

        // Fire again from Tank 1 towards Tank 2.
        arena.fire(1);
        // Advance projectiles.
        arena.tick();
        arena.tick();
        arena.tick();

        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after taking two hits.");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be declared the winner.");
        assertTrue(arena.getProjectiles().isEmpty(), "All projectiles should be removed after collisions.");
    }
}