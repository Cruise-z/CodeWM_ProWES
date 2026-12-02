
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior by constructing a fresh Arena
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at reset");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup: Fresh Arena, reset default fixture
        arena.reset();

        // Turn tank 1 to face SOUTH and attempt to move into obstacle at (1,2)
        arena.turnRight(1);
        arena.moveForward(1);

        // Assert that position of Tank 1 remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should be unchanged");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup: Fresh Arena, reset default fixture
        arena.reset();

        // First attack: Fire projectile from Tank 1 and advance ticks to hit Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Assert that Tank 2's health is reduced to 1 and projectile is removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after one hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack: Fire projectile from Tank 1 and advance ticks to destroy Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Assert that Tank 2 is destroyed, Tank 1 is the winner, and projectile is removed
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}