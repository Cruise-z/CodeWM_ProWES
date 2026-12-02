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
        
        // Check that there are exactly 2 tanks in the arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks in the arena");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it to its default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);
        
        // Attempt to move Tank 1 forward, which should block movement due to obstacle at (1,2)
        arena.moveForward(1);
        
        // Check that Tank 1's position remains (1,1) after blocked movement
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after blocked movement");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after blocked movement");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it to its default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Make two projectile hits from Tank 1 to Tank 2
        // First projectile attack: Tank 1 fires
        arena.fire(1);
        // Advance 3 ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Check that Tank 2's health is reduced to 1 after first hit and projectile list is empty
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectile list should be empty after first hit and projectile resolution");

        // Second projectile attack: Tank 1 fires again
        arena.fire(1);
        // Advance 3 ticks to let the projectile reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        
        // Check that Tank 2 is destroyed after second hit, projectile list is empty, and Tank 1 is declared as the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Projectile list should be empty after second hit and projectile resolution");
    }
}