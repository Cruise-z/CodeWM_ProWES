import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Arrange
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Act
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Assert
        assertEquals(-1, winnerId, "Winner ID should be -1 after reset");
        assertNotNull(tanks, "Tanks list should not be null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks after reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Arrange
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Act
        arena.turnRight(1); // Turn Tank 1 from EAST to SOUTH
        arena.moveForward(1); // Attempt to move Tank 1 into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);

        // Assert
        assertNotNull(tank1, "Tank 1 should not be null");
        assertEquals(1, tank1.getX(), "X coordinate of Tank 1 should remain 1");
        assertEquals(1, tank1.getY(), "Y coordinate of Tank 1 should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Arrange
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)

        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Assert after first hit
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after first hit");
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after first hit");

        // Second attack: Fire from Tank 1 again
        arena.fire(1);
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1)

        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        int winnerId = arena.getWinnerId();

        // Assert after second hit
        assertNotNull(tank2, "Tank 2 should not be null");
        assertEquals(0, tank2.getHealth(), "Health of Tank 2 should be 0 after second hit");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertNotNull(projectiles, "Projectiles list should not be null");
        assertEquals(0, projectiles.size(), "Projectiles list should be empty after second hit");
        assertEquals(1, winnerId, "Winner ID should be 1 after destroying Tank 2");
    }
}