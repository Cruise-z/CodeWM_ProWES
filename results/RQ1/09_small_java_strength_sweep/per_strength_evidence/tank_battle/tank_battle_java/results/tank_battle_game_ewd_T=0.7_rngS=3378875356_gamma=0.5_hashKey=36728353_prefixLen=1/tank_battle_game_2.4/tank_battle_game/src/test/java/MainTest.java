import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Arrange & Act
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Assert
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 after reset");
        assertEquals(2, arena.getTanks().size(), "There should be 2 tanks after reset");
        assertTrue(arena.getTanks().stream().allMatch(Main.Tank::isAlive), "Both tanks should be alive after reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Arrange
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1); // Turn from EAST to SOUTH

        // Act
        arena.moveForward(1); // Attempt to move into obstacle at (1,2)

        // Assert
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Arrange
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1 to hit Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hits Tank 2

        // Assert after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after first hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles after collision");

        // Second attack: Fire from Tank 1 to destroy Tank 2
        arena.fire(1); // Spawn projectile at (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), destroys Tank 2

        // Assert after second hit
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles after collision");
    }
}