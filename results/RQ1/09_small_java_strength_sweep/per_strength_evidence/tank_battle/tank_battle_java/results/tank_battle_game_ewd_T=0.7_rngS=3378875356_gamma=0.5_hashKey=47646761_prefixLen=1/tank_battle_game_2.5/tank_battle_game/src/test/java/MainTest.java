
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.isAlive(), "Both tanks should be alive at reset");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup: Fresh Arena, reset to default fixture
        arena.reset();

        // Action: Turn Tank 1 from EAST to SOUTH, then move forward
        arena.turnRight(1);  // Now facing SOUTH
        arena.moveForward(1);

        // Expectation: Position unchanged, Tank 1 stays at (1, 1)
        assertEquals(1, arena.getTank(1).getX(), "Tank 1's x-coordinate should be unchanged");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1's y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup: Fresh Arena, reset to default fixture
        arena.reset();

        // First attack: Fire projectile from Tank 1
        arena.fire(1);
        arena.tick();  // Move projectile to (2, 1)
        arena.tick();  // Move projectile to (3, 1)
        arena.tick();  // Move projectile to (4, 1)

        // Expectation: After first hit, Tank 2's health should be 1
        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2's health should be 1 after first hit");

        // Verify projectiles list is empty
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack: Fire another projectile from Tank 1
        arena.fire(1);
        arena.tick();  // Move projectile to (2, 1)
        arena.tick();  // Move projectile to (3, 1)
        arena.tick();  // Move projectile to (4, 1)
        arena.tick();  // Move projectile to (5, 1), hits Tank 2

        // Expectation: After second hit, Tank 2's health should be 0 and Tank 2 is dead
        assertEquals(0, arena.getTank(2).getHealth(), "Tank 2's health should be 0 after second hit");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed after second hit");

        // Verify projectiles list is empty
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");

        // Winner should be Tank 1
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
    }
}