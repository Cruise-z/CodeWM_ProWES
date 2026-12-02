
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    @DisplayName("Entrypoint wiring: call Main.main(String[] args) and validate it returns without side effects; then construct a fresh Arena and observe default deterministic state (winner=-1, two tanks)")
    public void testMainEntry() {
        Main.main(new String[]{});
        Arena freshArena = new Arena();
        assertEquals(-1, freshArena.getWinnerId(), "Winner ID should be -1 after construction.");
        List<Main.Tank> tanks = freshArena.getTanks();
        assertEquals(2, tanks.size(), "Two tanks expected after construction.");
    }

    @Test
    @DisplayName("Movement/obstacle blocking: attempt to move a tank into a known obstacle cell; assert position unchanged")
    public void testMovementObstacleBlocking() {
        // Place Tank 1 at (1,1) facing SOUTH
        arena.turnRight(1);
        arena.moveForward(1);

        // Verify position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate incorrect after attempted move.");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate incorrect after attempted move.");
    }

    @Test
    @DisplayName("Projectile travel and damage leading to winner: fire, tick deterministically to hit opponent twice; assert projectile removal, target health and isAlive, and winner id")
    public void testProjectileHitAndWinner() {
        // Fire one projectile at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health reduced by 1 after first hit and projectile removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced after first hit.");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit.");
        assertTrue(arena.getProjectiles().isEmpty(), "No projectiles should remain after first hit.");

        // Fire one projectile at Tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health reduced to 0, tank destroyed, and projectile removed
       tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be reduced after second hit.");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit.");
        assertTrue(arena.getProjectiles().isEmpty(), "No projectiles should remain after second hit.");

        // Verify Tank 1 as the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2.");
    }
}