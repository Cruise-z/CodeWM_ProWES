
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
        // Constructing a fresh Arena via A02
        new Main.Arena();
        
        // Checking default deterministic state (winner=-1, two tanks)
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture
        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        // Move Tank 1 forward
        arena.moveForward(1);
        
        // Checking if Tank 1 remains at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture
        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        
        // First attack: Tank 1 fires
        arena.fire(1);
        // Tick three times to advance projectile
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Checking if Tank 2 health is reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());
        
        // Second attack: Tank 1 fires
        arena.fire(1);
        // Tick three times to advance projectile
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Checking if Tank 2 is destroyed and winner is Tank 1
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}