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

        // Validate default state: winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks initially");

        // Validate tank positions and states
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 should be facing EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 x-coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 y-coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 should be facing WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 should be facing SOUTH");

        // Move Tank 1 forward, which should block at obstacle at (1,2)
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1, then tick three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate after first hit: Tank 2 health should be 1, no projectiles left
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should be left after hitting Tank 2");

        // Second attack: Fire from Tank 1, then tick three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Validate after second hit: Tank 2 should be destroyed, winnerId should be 1, no projectiles left
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should be left after hitting Tank 2");
    }
}