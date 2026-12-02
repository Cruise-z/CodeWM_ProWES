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
        arena.reset(); // Ensure a fresh state for each test
    }

    @Test
    public void testMainEntry() {
        // Main.main(new String[]{});
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.turnRight(Main.Arena.TANK_1_ID); // Turn Tank 1 to face SOUTH
        arena.moveForward(Main.Arena.TANK_1_ID); // Try to move forward into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(Main.Arena.TANK_1_ID);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // First attack from Tank 1 to Tank 2
        arena.fire(Main.Arena.TANK_1_ID);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) and hit Tank 2
        Main.Tank tank2 = arena.getTank(Main.Arena.TANK_2_ID);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after first hit");
        assertTrue(arena.getProjectiles().isEmpty(), "Projectiles list should be empty after collision");

        // Second attack from Tank 1 to destroy Tank 2
        arena.fire(Main.Arena.TANK_1_ID);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) and hit Tank 2 again
        tank2 = arena.getTank(Main.Arena.TANK_2_ID);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        assertTrue(arena.getProjectiles().isEmpty(), "Projectiles list should be empty after collision");
    }
}