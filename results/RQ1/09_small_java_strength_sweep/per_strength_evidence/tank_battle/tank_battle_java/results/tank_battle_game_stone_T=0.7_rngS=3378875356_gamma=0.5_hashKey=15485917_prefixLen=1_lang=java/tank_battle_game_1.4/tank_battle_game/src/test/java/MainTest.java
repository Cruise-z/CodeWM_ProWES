import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it runs without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Validate winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId(), "Expected winnerId to be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected exactly 2 tanks");

        // Verify initial tank states
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(1, tank1.getId(), "Expected tank 1 to have id 1");
        assertEquals(1, tank1.getX(), "Expected tank 1 to start at x=1");
        assertEquals(1, tank1.getY(), "Expected tank 1 to start at y=1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Expected tank 1 to start facing EAST");
        assertEquals(2, tank1.getHealth(), "Expected tank 1 to start with health 2");
        assertTrue(tank1.isAlive(), "Expected tank 1 to be alive");

        assertEquals(2, tank2.getId(), "Expected tank 2 to have id 2");
        assertEquals(5, tank2.getX(), "Expected tank 2 to start at x=5");
        assertEquals(1, tank2.getY(), "Expected tank 2 to start at y=1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Expected tank 2 to start facing WEST");
        assertEquals(2, tank2.getHealth(), "Expected tank 2 to start with health 2");
        assertTrue(tank2.isAlive(), "Expected tank 2 to be alive");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Reset the arena to the default fixture
        arena.reset();

        // Turn tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move tank 1 forward into the obstacle at (1, 2)
        arena.moveForward(1);

        // Verify that tank 1's position is unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Expected tank 1 to remain at x=1");
        assertEquals(1, tank1.getY(), "Expected tank 1 to remain at y=1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Reset the arena to the default fixture
        arena.reset();

        // First attack: Tank 1 fires a projectile towards Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2's health is reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Expected tank 2's health to be reduced to 1");

        // Verify that there are no remaining projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after first hit");

        // Second attack: Tank 1 fires another projectile towards Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify that Tank 2 is destroyed and Tank 1 is the winner
        assertFalse(tank2.isAlive(), "Expected tank 2 to be destroyed");
        assertEquals(1, arena.getWinnerId(), "Expected tank 1 to be the winner");

        // Verify that there are no remaining projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after second hit");
    }
}