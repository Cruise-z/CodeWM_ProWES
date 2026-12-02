import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method, which constructs a fresh Arena and returns immediately
        Main.main(new String[]{});
        
        // Construct a fresh Arena manually for observation
        Main.Arena arena = new Main.Arena();
        
        // Check that the winnerId is -1 initially
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 initially");
        
        // Check that there are exactly 2 tanks in the Arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks in the Arena");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to its default state
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should block movement due to the obstacle at (1,2)
        arena.moveForward(1);
        
        // Check that Tank 1's position remained unchanged at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to its default state
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Make two hits from Tank 1 to Tank 2
        // First shot: Tank 1 is at (1,1) facing EAST, so the projectile lands at (2,1)
        arena.fire(1);
        // Advance the projectiles three times so that the projectile hits Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Check that Tank 2's health is reduced to 1 after the first hit
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after the first hit");
        // Check that the projectiles list is empty
        assertTrue(arena.getProjectiles().isEmpty(), "There should be no active projectiles");

        // Second shot: Tank 1 is at (1,1) facing EAST, so the projectile lands at (2,1)
        arena.fire(1);
        // Advance the projectiles three times so that the projectile hits Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        
        // Check that Tank 2 is no longer alive after the second hit
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after taking 2 hits");
        // Check that the winnerId is set to 1 as Tank 1 is the survivor
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 as Tank 2 is destroyed");
        // Check that the projectiles list is empty
        assertTrue(arena.getProjectiles().isEmpty(), "There should be no active projectiles");
    }
}