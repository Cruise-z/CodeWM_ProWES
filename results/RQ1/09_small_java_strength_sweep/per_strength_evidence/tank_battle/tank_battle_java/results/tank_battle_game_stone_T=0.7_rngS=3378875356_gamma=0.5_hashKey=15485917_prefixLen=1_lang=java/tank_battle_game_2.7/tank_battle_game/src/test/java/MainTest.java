import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it runs without side effects
        Main.main(new String[]{});

        // Create a fresh Arena
        Main.Arena arena = new Main.Arena();

        // Assert that the default winner id is -1
        assertEquals(-1, arena.getWinnerId(), "Default winner id should be -1");

        // Assert that there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "Exactly 2 tanks should be present at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to the south
        arena.turnRight(1);

        // Move Tank 1 forward, which should block due to obstacle at (1,2)
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Tank 1 should not be null");

        // Assert that Tank 1's position remains (1,1)
        assertEquals(1, tank.getX(), "Tank 1's x-coordinate should be 1");
        assertEquals(1, tank.getY(), "Tank 1's y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1 to Tank 2
        arena.fire(1);
        
        // Advance the tick three times to move the projectile to Tank 2's position
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Get Tank 2's health after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1");

        // Assert that no projectiles remain
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "No projectiles should remain after hitting Tank 2");

        // Fire from Tank 1 to Tank 2 again
        arena.fire(1);
        
        // Advance the tick three times to move the projectile to Tank 2's position
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Get Tank 2's health after the second hit
        assertNotNull(tank2, "Tank 2 should still be non-null");
        assertEquals(0, tank2.getHealth(), "Tank 2's health should be reduced to 0");

        // Assert that Tank 2 is not alive
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");

        // Assert that Tank 1 is the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
    }

    @Test
    public void testProjectileMovement() {
        // Create a fresh Arena and reset it to the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1
        arena.fire(1);
        
        // Advance the tick once
        arena.tick();

        // Get the projectile position after the first tick
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(1, projectiles.size(), "Exactly one projectile should be present");

        Main.Projectile projectile = projectiles.get(0);
        assertNotNull(projectile, "Projectile should not be null");
        assertEquals(2, projectile.getX(), "Projectile's x-coordinate should be 2 after one tick");
        assertEquals(1, projectile.getY(), "Projectile's y-coordinate should be 1 after one tick");

        // Advance the tick another two times
        for (int i = 0; i < 2; i++) {
            arena.tick();
        }

        // Get the projectile position after the next two ticks
        projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(1, projectiles.size(), "Exactly one projectile should still be present");

        projectile = projectiles.get(0);
        assertNotNull(projectile, "Projectile should still be non-null");
        assertEquals(4, projectile.getX(), "Projectile's x-coordinate should be 4 after three ticks");
        assertEquals(1, projectile.getY(), "Projectile's y-coordinate should be 1 after three ticks");
    }
}