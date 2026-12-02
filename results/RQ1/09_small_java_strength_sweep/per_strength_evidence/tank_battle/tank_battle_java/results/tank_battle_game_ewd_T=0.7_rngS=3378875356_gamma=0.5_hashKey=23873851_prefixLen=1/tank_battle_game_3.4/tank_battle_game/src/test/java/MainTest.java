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

        // Verify the positions and initial states of the tanks.
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);
        assertEquals(1, tank1.getId(), "First tank should have id=1.");
        assertEquals(5, tank2.getId(), "Second tank should have id=2.");
        
        // Tank 1 is at position (1,1) facing east.
        assertEquals(1, tank1.getX(), "First tank should be at x=1.");
        assertEquals(1, tank1.getY(), "First tank should be at y=1.");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "First tank should be facing east.");

        // Tank 2 is at position (5,1) facing west.
        assertEquals(5, tank2.getX(), "Second tank should be at x=5.");
        assertEquals(1, tank2.getY(), "Second tank should be at y=1.");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Second tank should be facing west.");
        
        // Both tanks are alive and have health=2.
        assertEquals(2, tank1.getHealth(), "First tank should have health=2.");
        assertEquals(2, tank2.getHealth(), "Second tank should have health=2.");
        
        assertTrue(tank1.isAlive(), "First tank should be alive.");
        assertTrue(tank2.isAlive(), "Second tank should be alive.");
        
        // No projectiles should be in the fixture.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should be present in the default fixture.");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure a clean default fixture.
        arena.reset();

        // Rotate tank 1 from EAST to SOUTH (A06).
        arena.turnRight(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "First tank should be facing south.");

        // Attempt to move forward, which should be blocked by the obstacle at (1,2) (A07).
        arena.moveForward(1);
        tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "First tank should remain at x=1.");
        assertEquals(1, tank1.getY(), "First tank should remain at y=1.");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure a clean default fixture.
        arena.reset();

        // First attack from Tank 1 to Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the state after the first hit.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Second tank should have health reduced to 1 after the first hit.");
        
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after the first hit.");
        
        // Second attack from Tank 1 to Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the final state after the second hit.
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Second tank should be destroyed after the second hit.");
        
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "First tank should be the winner after destroying the second tank.");
        
        // No remaining projectiles should be in the fixture.
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after the final state.");
    }
}