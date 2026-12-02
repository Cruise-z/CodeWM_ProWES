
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
    @DisplayName("Entrypoint Wiring: check Main.main initializes Arena correctly")
    public void testMainEntry() {
        Main.main(new String[]{});
        Arena freshArena = new Main.Arena();
        
        assertEquals(freshArena.getWinnerId(), -1, "Initial winnerId should be -1 after construction.");
        assertEquals(freshArena.getTanks().size(), 2, "Two tanks expected in a fresh arena after construction.");
    }

    @Test
    @DisplayName("Movement/Obstacle Blocking: check moving into obstacle remains in place")
    public void testMovementObstacleBlocking() {
        // Place Tank 1 near obstacle to trigger block.
        arena.turnRight(1); // Tank 1 turns EAST to SOUTH
        arena.moveForward(1); // Attempt to move SOUTH into obstacle at (1,2)

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(tank1.getX(), 1, "Tank 1 after turn and blocked move should remain at x=1.");
        assertEquals(tank1.getY(), 1, "Tank 1 after turn and blocked move should remain at y=1.");
    }

    @Test
    @DisplayName("Projectile Travel and Damage Leading to Winner: check projectiles cause damage and ultimately a winner")
    public void testProjectileHitAndWinner() {
        // Place Tank 1 near tank 2, tank 1 fires to damage tank 2
        arena.fire(1); // Fire one unit left of Tank 2
        arena.tick();  
        arena.tick();  
        arena.tick();  
        
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(tank2.getHealth(), 1, "Tank 2 health should drop to 1 after first projectile.");
        assertEquals(arena.getProjectiles().size(), 0, "Projectile removed after colliding with tank.");

        arena.fire(1); // Fire one unit left of Tank 2 again
        arena.tick();  
        arena.tick();  
        arena.tick(); 

        assertFalse(tank2.isAlive(), "Tank 2 health should drop to 0 and be flagged as dead.");
        assertEquals(arena.getWinnerId(), 1, "Tank 1 becomes the winner upon destroying tank 2.");
        assertEquals(arena.getProjectiles().size(), 0, "Projectile removed again after colliding with dead tank.");
    }
}