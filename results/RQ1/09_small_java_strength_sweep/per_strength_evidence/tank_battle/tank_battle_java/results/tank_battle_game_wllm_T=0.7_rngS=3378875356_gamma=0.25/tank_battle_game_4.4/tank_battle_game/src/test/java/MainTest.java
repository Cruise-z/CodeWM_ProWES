
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method and construct a fresh Arena to ensure default behavior
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Check that the main method returns without side effects and sets up a clean default state
        assertEquals(-1, arena.getWinnerId()); // No winner yet
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size()); // Exactly two tanks
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset to ensure default behavior
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH then attempt to move into an obstacle cell
        arena.turnRight(1); // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1); // Attempt to move into position (1,2)

        // Verify that the attempted move into position (1,2) is blocked, so coordinates remain unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX()); // Position X of Tank 1 remains 1
        assertEquals(1, tank1.getY()); // Position Y of Tank 1 remains 1
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to ensure default behavior
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Have Tank 1 shoot two projectiles at Tank 2
        // Note: Tank 1 is initially at (1,1) facing east. Obstacle at (2,2); Tank 2 is initially at (5,1)
        // Projectile from Tank 1 to position (2,1)
        // After three ticks, projectile hits Tank 2, damaging it from health 2 -> 1
        // Repeat the above steps: Tank 1 to position (2,1); another tick: Tank 2, from health 1 -> 0; destroyed.
        // Verify winner state

        // First shot to damage Tank 2
        arena.fire(1); // Projectile from Tank 1 to position (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance 3 ticks
        }
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth()); // Health of Tank 2 is now 1 after taking 1 damage
        assertFalse(tank2.isAlive()); // Not relevant here, tank will still show as alive until checked after another shot (second half will confirm dead and win declared by the Arena)
        assertTrue(tank2.isAlive()); // Health > 0 keeps Tank alive until explicitly verified
        assertEquals(0, arena.getProjectiles().size()); // No projectiles left after hit and remove

        // Second shot to destroy Tank 2
        arena.fire(1); // Projectile from Tank 1 to position (2,1)
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance 3 more ticks
        }
        assertFalse(tank2.isAlive()); // Health of Tank 2 is now 0; destroyed
        assertEquals(-1, tank2.getHealth()); // Health shows -1 after taking 1 more damage and dying
        assertEquals(1, arena.getWinnerId()); // Verify winner state: Tank 1 is declared as the winner with id = 1 after destroying Tank 2
        assertEquals(0, arena.getProjectiles().size()); // No projectiles left after hit and remove
    }
}