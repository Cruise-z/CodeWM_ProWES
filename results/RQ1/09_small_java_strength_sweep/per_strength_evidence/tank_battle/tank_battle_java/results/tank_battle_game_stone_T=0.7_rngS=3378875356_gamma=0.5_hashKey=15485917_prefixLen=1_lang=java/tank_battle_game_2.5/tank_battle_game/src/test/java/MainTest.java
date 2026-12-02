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
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's health after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after the first hit");

        // Assert that no projectiles remain after the first hit
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "No projectiles should remain after the first hit");

        // Fire from Tank 1 to Tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check Tank 2's state after the second hit
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(false, tank2.isAlive(), "Tank 2 should be destroyed after the second hit");

        // Assert that the winner id is now 1
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");

        // Assert that no projectiles remain after the second hit
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "No projectiles should remain after the second hit");
    }
}