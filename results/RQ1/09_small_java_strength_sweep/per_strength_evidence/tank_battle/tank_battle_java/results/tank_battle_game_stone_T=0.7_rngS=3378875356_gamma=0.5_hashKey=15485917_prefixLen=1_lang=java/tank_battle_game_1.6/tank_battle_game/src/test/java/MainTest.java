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

        // Validate default state
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1's position remains unchanged at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2's health is reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");

        // Verify no projectiles remain
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after first hit");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed and Tank 1 is the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after second hit");

        // Verify no projectiles remain
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after second hit");
    }
}