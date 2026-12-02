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
        
        // Tank 1 is at position (1,1) facing east with 2 health and is alive.
        assertEquals(1, tank1.getX(), "Tank 1 should be at x=1.");
        assertEquals(1, tank1.getY(), "Tank 1 should be at y=1.");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 should be facing east.");
        assertEquals(2, tank1.getHealth(), "Tank 1 should have health=2.");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive.");
        
        // Tank 2 is at position (5,1) facing west with 2 health and is alive.
        assertEquals(5, tank2.getX(), "Tank 2 should be at x=5.");
        assertEquals(1, tank2.getY(), "Tank 2 should be at y=1.");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 should be facing west.");
        assertEquals(2, tank2.getHealth(), "Tank 2 should have health=2.");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive.");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH (A06).
        arena.turnRight(1);
        arena.turnRight(1);

        // Attempt to move Tank 1 into the obstacle at (1,2) (A07).
        arena.moveForward(1);

        // Verify Tank 1's position is unchanged (A17, A18).
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1.");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1.");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 fires at Tank 2 (A08).
        arena.fire(1);
        // Advance the game state three ticks (A09).
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken damage and the projectile is removed (A11, A20, A12).
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have health reduced to 1.");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles.");

        // Tank 1 fires again at Tank 2.
        arena.fire(1);
        // Advance the game state three ticks.
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has been destroyed and Tank 1 is declared the winner (A11, A21, A13).
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead.");
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner Id should be 1.");
        // Verify no remaining projectiles.
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles.");
    }
}