import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setup() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        assertDoesNotThrow(() -> Main.main(new String[0]));
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test moving Tank 1 into an obstacle
        arena.turnRight(1);  // Tank 1 now facing South
        arena.moveForward(1);  // Attempt to move into cell (1,2) which is occupied by an obstacle
        assertEquals(1, arena.getTank(1).getX());  // Tank 1's position should remain (1,1)
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile hitting tank and determining a winner
        arena.fire(1);  // Tank 1 fires a projectile towards Tank 2
        arena.tick();  // Move projectile to (2,1)
        arena.tick();  // Move projectile to (3,1)
        arena.tick();  // Move projectile to (4,1)
        assertEquals(1, arena.getTank(2).getHealth());  // Tank 2's health should be reduced to 1
        assertEquals(0, arena.getProjectiles().size());  // Projectiles list should be empty
        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();  // Move projectile to (2,1)
        arena.tick();  // Move projectile to (3,1)
        arena.tick();  // Move projectile to (4,1)
        arena.tick();  // Move projectile to (5,1) where it collides with Tank 2
        assertEquals(false, arena.getTank(2).isAlive());  // Tank 2's health should be reduced to 0 and destroyed
        assertEquals(0, arena.getTank(2).getHealth());
        assertEquals(0, arena.getProjectiles().size());  // Projectiles list should be empty
        assertEquals(1, arena.getWinnerId());  // Tank 1 should be declared as the winner
    }
}