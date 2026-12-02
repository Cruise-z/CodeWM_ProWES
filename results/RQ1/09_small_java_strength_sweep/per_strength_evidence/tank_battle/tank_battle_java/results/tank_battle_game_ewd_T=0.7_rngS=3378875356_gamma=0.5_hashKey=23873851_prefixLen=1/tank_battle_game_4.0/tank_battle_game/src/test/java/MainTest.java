import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Verify the default state of the Arena.
        assertEquals(-1, arena.getWinnerId(), "Winner Id should be -1 after initialization.");
        
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks in the default fixture.");
        
        // Verify the position and direction of Tank 1.
        Main.Tank tank1 = tanks.get(0);
        assertEquals(1, tank1.getId(), "First tank should be tank 1.");
        assertEquals(1, tank1.getX(), "Initial X position of Tank 1 should be 1.");
        assertEquals(1, tank1.getY(), "Initial Y position of Tank 1 should be 1.");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Initial direction of Tank 1 should be EAST.");
        
        // Verify the position and direction of Tank 2.
        Main.Tank tank2 = tanks.get(1);
        assertEquals(2, tank2.getId(), "Second tank should be tank 2.");
        assertEquals(5, tank2.getX(), "Initial X position of Tank 2 should be 5.");
        assertEquals(1, tank2.getY(), "Initial Y position of Tank 2 should be 1.");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Initial direction of Tank 2 should be WEST.");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset to default.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 from EAST to SOUTH.
        arena.turnRight(1);
        arena.moveForward(1);
        
        // Verify Tank 1 is at the same position because the move was blocked by an obstacle.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Position x of Tank 1 should remain 1.");
        assertEquals(1, tank1.getY(), "Position y of Tank 1 should remain 1.");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to default.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 fires at Tank 2.
        arena.fire(1);
        // Advance the tick 3 times for the projectile to hit Tank 2.
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the state after the first hit.
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 should be reduced to 1.");
        assertEquals(0, projectiles.size(), "Projectile should be removed after collision.");

        // Tank 1 fires at Tank 2 again.
        arena.fire(1);
        // Advance the tick 3 times for the projectile to hit Tank 2.
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the final state.
        tank2 = arena.getTank(2);
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit.");
        assertEquals(1, winnerId, "Winner Id should be set to Tank 1.");
        assertEquals(0, projectiles.size(), "Projectile should be removed after collision.");
    }
}