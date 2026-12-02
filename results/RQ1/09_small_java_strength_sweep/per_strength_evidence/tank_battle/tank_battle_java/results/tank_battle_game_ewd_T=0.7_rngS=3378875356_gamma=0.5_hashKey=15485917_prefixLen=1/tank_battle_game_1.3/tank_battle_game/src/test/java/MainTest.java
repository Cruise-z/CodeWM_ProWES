import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main and ensure it returns without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Validate default deterministic state (winner=-1, two tanks)
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId to be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Expected tanks list to be non-null");
        assertEquals(2, tanks.size(), "Expected exactly 2 tanks initially");

        // Verify each tank's initial state
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Expected tank with id 1 to be non-null");
        assertEquals(1, tank1.getId(), "Expected tank 1 id to be 1");
        assertEquals(1, tank1.getX(), "Expected tank 1 x-coordinate to be 1");
        assertEquals(1, tank1.getY(), "Expected tank 1 y-coordinate to be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Expected tank 1 direction to be EAST");
        assertEquals(2, tank1.getHealth(), "Expected tank 1 health to be 2");
        assertTrue(tank1.isAlive(), "Expected tank 1 to be alive");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Expected tank with id 2 to be non-null");
        assertEquals(2, tank2.getId(), "Expected tank 2 id to be 2");
        assertEquals(5, tank2.getX(), "Expected tank 2 x-coordinate to be 5");
        assertEquals(1, tank2.getY(), "Expected tank 2 y-coordinate to be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Expected tank 2 direction to be WEST");
        assertEquals(2, tank2.getHealth(), "Expected tank 2 health to be 2");
        assertTrue(tank2.isAlive(), "Expected tank 2 to be alive");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which attempts to move into obstacle at (1,2)
        arena.moveForward(1);

        // Assert that Tank 1's position remains unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Expected tank with id 1 to be non-null");
        assertEquals(1, tank1.getX(), "Expected tank 1 x-coordinate to remain 1");
        assertEquals(1, tank1.getY(), "Expected tank 1 y-coordinate to remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires a projectile towards Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)

        // Verify projectile is gone and Tank 2's health is reduced to 1
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Expected projectiles list to be non-null");
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after hitting Tank 2");
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Expected tank with id 2 to be non-null");
        assertEquals(1, tank2.getHealth(), "Expected tank 2 health to be reduced to 1");

        // Second attack: Tank 1 fires another projectile towards Tank 2
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1) where Tank 2 resides

        // Verify projectile is gone, Tank 2 is destroyed, and Tank 1 is the winner
        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Expected projectiles list to be non-null");
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after hitting Tank 2 again");
        tank2 = arena.getTank(2);
        assertNotNull(tank2, "Expected tank with id 2 to be non-null");
        assertFalse(tank2.isAlive(), "Expected tank 2 to be destroyed");
        assertEquals(1, arena.getWinnerId(), "Expected tank 1 to be the winner");
    }
}