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
        assertEquals(1, tank1.getX(), "First tank should be at x=1.");
        assertEquals(5, tank2.getX(), "Second tank should be at x=5.");
        assertEquals(1, tank1.getY(), "First tank should be at y=1.");
        assertEquals(1, tank2.getY(), "Second tank should be at y=1.");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "First tank should be facing east.");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Second tank should be facing west.");
        assertEquals(2, tank1.getHealth(), "First tank should have health=2.");
        assertEquals(2, tank2.getHealth(), "Second tank should have health=2.");
        assertTrue(tank1.isAlive(), "First tank should be alive.");
        assertTrue(tank2.isAlive(), "Second tank should be alive.");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 from EAST to SOUTH and attempt to move forward.
        arena.turnRight(1);
        arena.moveForward(1);

        // Verify the position of Tank 1.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "First tank should remain at x=1 after attempting invalid move.");
        assertEquals(1, tank1.getY(), "First tank should remain at y=1 after attempting invalid move.");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 fires at Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the state after the first projectile impact.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Second tank should have health reduced to 1 after the first hit.");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the impact.");

        // Tank 1 fires at Tank 2 again.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the state after the second projectile impact.
        tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth(), "Second tank should have health reduced to 0 after the second hit.");
        assertFalse(tank2.isAlive(), "Second tank should be dead after the second hit.");
        assertEquals(1, arena.getWinnerId(), "First tank should be the winner after destroying the second tank.");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the impact.");
    }
}