import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it constructs an Arena and returns without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Validate default deterministic state
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");

        // Verify initial state of tanks
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial X should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial Y should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");
        assertEquals(Main.Arena.INITIAL_TANK_HEALTH, tank1.getHealth(), "Tank 1 health should be initial health");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial X should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial Y should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");
        assertEquals(Main.Arena.INITIAL_TANK_HEALTH, tank2.getHealth(), "Tank 2 health should be initial health");

        // Verify no projectiles initially
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");

        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should be facing SOUTH");

        // Move Tank 1 forward which should block due to obstacle at (1,2)
        arena.moveForward(1);
        assertEquals(1, tank1.getX(), "Tank 1 X should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");

        // First attack: Tank 1 fires a projectile
        arena.fire(1);

        // Advance projectiles three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify projectile removed and tank 2 health reduced to 1
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Second attack: Tank 1 fires another projectile
        arena.fire(1);

        // Advance projectiles three times
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify projectile removed, tank 2 destroyed, and tank 1 wins
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after second hit");
    }
}