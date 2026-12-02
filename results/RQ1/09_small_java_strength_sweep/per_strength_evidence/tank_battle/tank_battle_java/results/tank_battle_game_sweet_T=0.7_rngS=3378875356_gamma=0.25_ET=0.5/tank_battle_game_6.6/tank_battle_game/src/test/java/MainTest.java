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
        assertEquals(2, tanks.size(), "There should be 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset to default state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH then attempt to move forward
        arena.turnRight(1); // Rotate Tank 1 to FACE SOUTH
        arena.moveForward(1);

        // VerifyTank 1 remains at original position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to default state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 fire at Tank 2
        arena.fire(1);

        // Advance simulation for Tank 2's health to 1
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // VerifyTank 2 health is reduced to 1 after first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles");

        // Have Tank 1 fire at Tank 2 again
        arena.fire(1);

        // Advance simulation for Tank 2's health to 0 and win for Tank 1
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // VerifyTank 2 is no longer alive, has winning status, and win for Tank 1
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");
        // Verify no active projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles");

        // VerifyTank 1 is still alive, has winning status, and win for Tank 1
        Main.Tank tank1 = arena.getTank(1);
        assertTrue(tank1.isAlive(), "Tank 1 should remain alive");
    }
}