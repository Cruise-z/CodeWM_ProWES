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

        // Verify the position of Tank 1 after attempting to move into an obstacle.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X position should remain 1 after attempting invalid move into obstacle at (1,2).");
        assertEquals(1, tank1.getY(), "Tank 1 Y position should remain 1 after attempting invalid move into obstacle at (1,2).");

        // Verify the position and direction of Tank 1.
        Main.Direction directionOfTank1 = tank1.getDirection();
        assertEquals(Main.Direction.SOUTH, directionOfTank1, "Tank 1 should be facing SOUTH after turning from EAST to SOUTH.");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to default.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 fires at Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 takes 1 damage from the shot.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should take 1 damage from the shot, health should be 1.");
        
        // Verify no more projectiles remain.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the shot hits Tank 2.");
        
        // Tank 1 fires again at Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 takes 2nd damage and becomes destroyed.
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after taking a total of two shots.");
        
        // Verify no more projectiles remain.
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the shot hits Tank 2.");
        
        // Verify Tank 1 wins.
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner Id should be set to Tank 1 after defeating Tank 2.");
    }

}