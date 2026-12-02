
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Constructing a fresh Arena via A02
        arena = new Main.Arena();
        
        // Checking winnerId
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        
        // Checking number of tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Resetting the arena to ensure default state
        arena.reset();

        // Turning Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempting to move Tank 1 into the obstacle at (1,2)
        arena.moveForward(1);

        // Checking Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after blocked move");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after blocked move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Resetting the arena to ensure default state
        arena.reset();

        // First attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Checking Tank 2's health after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit");

        // Checking that no projectiles remain
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after first hit");

        // Second attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Checking that Tank 2 is destroyed and winnerId is set to 1
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");

        // Checking that no projectiles remain
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after second hit");
    }
}