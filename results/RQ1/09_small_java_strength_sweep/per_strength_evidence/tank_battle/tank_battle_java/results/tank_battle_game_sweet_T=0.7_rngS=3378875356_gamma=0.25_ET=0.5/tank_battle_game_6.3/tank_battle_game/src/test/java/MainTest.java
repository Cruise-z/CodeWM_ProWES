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
        arena.turnRight(1); // Rotate Tank 1 to face SOUTH
        arena.moveForward(1); // Attempt to move into position (1,2)

        // Verify that Tank 1 remains at the same position (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset to default state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Make two hits from Tank 1 to Tank 2
        // First shot should hit Tank 2, reducing its health to 1
        arena.fire(1); // Projectile from (2,1) targeting (2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,5,1)
        arena.tick();  
        arena.tick();  
        arena.tick();  
        
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be 1 after first hit");

        // Verify no active projectiles
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles");

        // Second shot should destroy Tank 2, tank.isAlive == false and sets winner to Tank 1
        arena.fire(1);  
        arena.tick();  
        arena.tick();  
        arena.tick(); 

        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after destroying Tank 2");       
        // Verify no active projectiles
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no active projectiles");

        
    }
}