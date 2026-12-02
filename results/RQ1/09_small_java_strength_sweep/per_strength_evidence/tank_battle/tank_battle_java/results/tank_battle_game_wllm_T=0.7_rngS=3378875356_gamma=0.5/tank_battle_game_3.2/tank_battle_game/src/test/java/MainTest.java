
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and verify it doesn't throw an exception
        Main.main(new String[]{});

        // Construct a new Arena and verify its initial state
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a new Arena and reset it to the initial state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1's position has not changed
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a new Arena and reset it to the initial state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 fire at Tank 2
        arena.fire(1);

        // Advance the game tick three times to let the projectile hit Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health has been reduced by 1 and the projectile has been removed
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after first hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles after first hit");

        // Have Tank 1 fire at Tank 2 again
        arena.fire(1);

        // Advance the game tick three times to let the projectile hit Tank 2 again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health has dropped to 0 and has been destroyed, setting Tank 1 as the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after second hit");
        assertEquals(0, tank2.getHealth(), "Tank 2's health should be 0 after second hit");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles after second hit");
        assertEquals(1, arena.getWinnerId(), "The winner id should be 1 after Tank 2 is destroyed");
    }
}