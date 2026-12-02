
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
        // Construct and initialize a new Arena to simulate Main.main()
        Main.Arena testArena = new Main.Arena();
        
        assertEquals(-1, testArena.getWinnerId(), "Winner ID should be -1 after construction.");
        assertEquals(2, testArena.getTanks().size(), "There should be exactly 2 tanks after construction.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset arena to ensure default state
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's X position should remain 1 after blocked move attempt.");
        assertEquals(1, tank1.getY(), "Tank 1's Y position should remain 1 after blocked move attempt.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset arena to ensure default state
        arena.reset();

        // Fire one projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the projectiles
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's health is reduced after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit.");

        // Verify no projectiles remain after first hit
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after first hit.");

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        // Advance the projectiles
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed after second hit and no longer alive
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit and no longer alive.");

        // Verify Tank 1 becomes the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be declared the winner after destroying Tank 2.");

        // Verify no projectiles remain after second hit
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after second hit.");
    }
}