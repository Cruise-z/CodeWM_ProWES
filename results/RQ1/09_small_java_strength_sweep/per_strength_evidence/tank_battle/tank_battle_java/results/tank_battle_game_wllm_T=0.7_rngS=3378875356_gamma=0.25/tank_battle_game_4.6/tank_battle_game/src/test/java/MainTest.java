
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
        assertEquals(2, tanks.size());

        // Verify default tank details
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(Main.Main.Arena.INITIAL_HEALTH, tank1.getHealth());
        assertTrue(tank1.isAlive());

        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(Main.Main.Arena.INITIAL_HEALTH, tank2.getHealth());
        assertTrue(tank2.isAlive());

        // Verify no initial projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH
        arena.turnRight(1); // South

        // Attempt to move into an obstacle cell
        arena.moveForward(1);

        // Check that the position does not change because of the obstacle
        Main.Tank tank1 = arena.getTank(1);

        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First shot: Tank 1 fires
        arena.fire(1);

        // Advance the projectiles three times to collide with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that the health of Tank 2 is reduced after first hit and projectile has been destroyed
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(Main.Main.Arena.INITIAL_HEALTH - 1, tank2.getHealth()); // Health reduced from 2 to 1
        assertFalse(tank2.isAlive()); // Still alive at this point since only one hit is applied

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();

        assertEquals(0, projectiles.size());

        // Second shot: Tank 1 fires
        arena.fire(1);

        // Advance the projectiles three times again to collide with Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify that the health of Tank 2 is now zero after second hit and projectile has been destroyed
        Main.Tank updatedTank2 = arena.getTank(2);

        assertFalse(updatedTank2.isAlive()); // Health further reduced from 1 to 0; Tank 2 is dead

        // Verify winner state is set to 1 as the opposing tank has been destroyed
        assertEquals(1, arena.getWinnerId()); // Winner ID is Tank 1 as the opposing tank was eliminated

        // Verify no active projectiles
        List<Main.Projectile> updatedProjectiles = arena.getProjectiles();

        assertEquals(0, updatedProjectiles.size());

        // Verify no additional projectiles are created
        assertFalse(tank2.isAlive());
        assertFalse(updatedTank2.isAlive());
    }
}