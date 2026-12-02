import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected
        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertEquals(2, tanks.size(), "Arena should have 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup fixture: Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Actions: Turn Tank 1 to SOUTH and move forward
        arena.turnRight(1);
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should not be null");

        // Expected
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup fixture: Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and ticks three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Get Tank 2's health after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");

        // Expected
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after the first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after the first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after the first tick");

        // Second attack: Tank 1 fires again and ticks three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Get Tank 2's state and arena winner after the second hit
        Main.Tank tank2AfterSecondHit = arena.getTank(2);
        assertNotNull(tank2AfterSecondHit, "Tank 2 should still be retrievable from the arena");

        // Expected
        assertFalse(tank2AfterSecondHit.isAlive(), "Tank 2 should be destroyed after the second hit");
        assertEquals(1, arena.getWinnerId(), "The winner id should be 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after the second tick");
    }
}