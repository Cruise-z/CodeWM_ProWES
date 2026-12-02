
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
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks.");
    }

    @Test
    @DisplayName("Movement/obstacle blocking: attempt to move a tank into a known obstacle cell; assert position unchanged")
    public void testMovementObstacleBlocking() {
        // Place Tank 1 at (1,1) facing SOUTH
        arena.turnRight(1);
        arena.turnRight(1);

        // Attempt to move Tank 1 into obstacle at (1,2)
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's X position should remain 1 after attempted move.");
        assertEquals(1, tank1.getY(), "Tank 1's Y position should remain 1 after attempted move.");
    }

    @Test
    @DisplayName("Projectile travel and damage leading to winner: fire, tick deterministically to hit opponent twice; assert projectile removal, target health and isAlive, and winner id")
    public void testProjectileHitAndWinner() {
        // Place Tank 1 at (1,1) facing EAST and Tank 2 at (5,1) facing WEST
        // Fire one projectile from Tank 1 towards Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1)
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should drop to 1 after first hit.");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting tank.");

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1)
        tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth(), "Tank 2 health should drop to 0 after second hit.");
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after health reaches 0.");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner.");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after destroying tank.");
    }
}