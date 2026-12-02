import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and construct a fresh Arena
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Verify default state: winnerId should be -1 and there should be 2 tanks
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in the default setup");

        // Verify initial states of tanks
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial X-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial Y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 initial health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive initially");

        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial X-coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial Y-coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 initial health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should block movement due to obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1 remains at initial position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1 after blocked move");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1 after blocked move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 fire at Tank 2
        arena.fire(1);

        // Advance simulation 3 ticks to let projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify initial hit: Tank 2 health reduced from 2 to 1, projectile removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(2, tank2.getId(), "Tank 2 ID should remain 2 post-hit");
        assertFalse(tank2.isAlive(), "Tank 2 should remain alive post-first hit for additional verification");

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles should remain after first hit collision");

        // Have Tank 1 fire at Tank 2 again
        arena.fire(1);

        // Advance simulation 3 ticks to let projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify critical hit: Tank 2 health reduced from 1 to 0, projectile removed, tank destroyed, tank 1 declared winner
        Main.Tank updatedTank2 = arena.getTank(2);
        assertEquals(0, updatedTank2.getHealth(), "Tank 2 health should be reduced to 0 after second hit");
        assertFalse(updatedTank2.isAlive(), "Tank 2 should be destroyed after second hit taking 1 more damage");
        assertFalse(updatedTank2.isAlive(), "Tank 2 isAlive method should detect 0 health post-critical hit and indicate destruction");

        // Verify winner state is properly set for Tank 1 as the survivor
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2, signifying victory for Tank 1");

        // Verify no active projectiles
        List<Main.Projectile> finalProjectiles = arena.getProjectiles();
        assertEquals(0, finalProjectiles.size(), "No active projectiles should remain after critical hit collision leading to destruction");
    }
}