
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
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        arena.turnRight(1); // Turn Tank 1 to face SOUTH (A06)
        arena.moveForward(1); // Attempt to move into (1,2) (A07)

        // Verify position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.

        // First attack: Tank 1 fires (A08)
        arena.fire(1);
        // Tick three times to move the projectile into Tank 2
        arena.tick(); // First tick
        arena.tick(); // Second tick
        arena.tick(); // Third tick

        // Verify Tank 2 health == 1; projectiles size == 0
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack: Tank 1 fires again (A08)
        arena.fire(1);
        // Tick three times to move the projectile into Tank 2
        arena.tick(); // First tick
        arena.tick(); // Second tick
        arena.tick(); // Third tick

        // Verify Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}