
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and verify it doesn't throw an exception.
        Main.main(new String[]{});

        // Construct a fresh Arena and verify its initial state.
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to the initial state.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH.
        arena.turnRight(1);

        // Move Tank 1 forward, which should be blocked by the obstacle at (1,2).
        arena.moveForward(1);

        // Verify Tank 1's position has not changed.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain at 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to the initial state.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire a projectile from Tank 1 towards Tank 2.
        arena.fire(1);

        // Advance the game tick to allow the projectile to hit Tank 2.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after the first hit");

        // Verify no projectiles are left in the arena.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after the first hit");

        // Fire another projectile from Tank 1 towards Tank 2.
        arena.fire(1);

        // Advance the game tick to allow the projectile to hit and destroy Tank 2.
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed.
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after the second hit");

        // Verify Tank 1 is declared as the winner.
        assertEquals(1, arena.getWinnerId(), "The winner should be Tank 1 after destroying Tank 2");

        // Verify no projectiles are left in the arena.
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no projectiles left after the second hit");
    }
}