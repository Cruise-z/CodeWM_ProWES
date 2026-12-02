import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Verify default state: winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify position of Tank 1 remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);
        // Advance the game tick three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health is reduced to 1 and projectiles list is empty
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);
        // Advance the game tick three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed and winnerId is set to 1, projectiles list is empty
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after second hit");
    }
}