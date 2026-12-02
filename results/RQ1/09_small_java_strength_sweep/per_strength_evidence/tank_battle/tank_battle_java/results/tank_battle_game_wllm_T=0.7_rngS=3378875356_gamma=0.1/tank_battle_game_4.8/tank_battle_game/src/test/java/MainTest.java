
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
        assertEquals(-1, freshArena.getWinnerId());
        assertEquals(2, freshArena.getTanks().size());
    }

    @Test
    @DisplayName("Movement/obstacle blocking: attempt to move a tank into a known obstacle cell; assert position unchanged")
    public void testMovementObstacleBlocking() {
        // Turn Tank 1 south (from east)
        arena.turnRight(1);
        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    @DisplayName("Projectile travel and damage leading to winner: fire, tick deterministically to hit opponent twice; assert projectile removal, target health and isAlive, and winner id")
    public void testProjectileHitAndWinner() {
        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        // Tick the projectiles
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Verify Tank 2 health is reduced after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Fire again from Tank 1 towards Tank 2
        arena.fire(1);
        // Tick the projectiles
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health is reduced after second hit and is destroyed
        assertEquals(0, tank2.getHealth());
        assertFalse(tank2.isAlive());

        // Verify winner is Tank 1
        assertEquals(1, arena.getWinnerId());

        // Verify no active projectiles
        assertEquals(0, arena.getProjectiles().size());
    }
}