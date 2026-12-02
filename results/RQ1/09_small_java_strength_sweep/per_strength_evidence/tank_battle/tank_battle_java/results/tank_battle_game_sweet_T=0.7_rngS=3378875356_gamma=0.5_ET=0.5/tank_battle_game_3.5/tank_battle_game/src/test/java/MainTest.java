import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method which constructs an Arena and returns immediately
        Main.main(new String[]{});
        
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        
        // Verify the winner id is -1 (no winner yet)
        assertEquals(-1, arena.getWinnerId());

        // Verify there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward (attempt to move into (1,2), which is an obstacle)
        arena.moveForward(1);

        // Verify the position of Tank 1 remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game tick 3 times to let the projectile hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1 and no projectiles are left
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game tick 3 times to let the projectile hit Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed and the winner is Tank 1, with no projectiles left
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}