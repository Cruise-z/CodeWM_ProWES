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
        // Construct a fresh Arena and reset fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 to face SOUTH then move forward
        arena.turnRight(1);  // Rotate Tank 1 to FACE SOUTH
        arena.moveForward(1);   //Attempt to move into position (1,2)

        // Verify position: Tank 1 remains at original position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Prepare an attack: Tank 1 fires
        arena.fire(1);  
        // Advance 3 ticks
        arena.tick();  
        arena.tick();  
        arena.tick();  

        // Check tank 2 health before another shot; verify 1 remaining hit point on Tank 2
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");

        // Prepare an attack: Tank 1 fires again
        arena.fire(1);  
        // Advance 3 ticks
        arena.tick();  
        arena.tick();  
        arena.tick();  

        // Verify winner: Tank 1 is declared as the winner with 0 hits from previous attacks; Tank 2 is dead
        assertFalse(tank2.isAlive(), "Tank 2 should have been destroyed");
        // Verify winner: Tank 1 is declared as the winner with 0 hits from previous attacks; Tank 2 is dead
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");  // Verify winner: Tank 1 is declared as the winner with 0 hits from previous attacks; Tank 2 is dead

        // Verify no active projectiles: projectiles are deleted on successful strikes or impacts
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No active projectiles should remain");
    }
}