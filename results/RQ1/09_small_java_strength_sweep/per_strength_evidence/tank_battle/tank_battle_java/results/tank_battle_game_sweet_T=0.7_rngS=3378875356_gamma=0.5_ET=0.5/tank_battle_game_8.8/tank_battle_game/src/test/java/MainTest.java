
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method which constructs an Arena and returns immediately
        Main.main(new String[]{});
        
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        
        // Verify the winner id is -1 (no winner yet)
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        
        // Verify there are exactly 2 tanks in the arena
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks in the arena initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset(); 

        // Rotate Tank 1 from EAST to SOUTH
        arena.turnRight(1); 

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);

        // Verify Tank 1's position remains (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with the default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Perform the first attack: Tank 1 fires at Tank 2
        arena.fire(1); 

        // Advance the projectiles three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1 and the projectiles list is empty
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Perform the second attack: Tank 1 fires again at Tank 2
        arena.fire(1);

        // Advance the projectiles three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed and the winner is Tank 1, also verify projects list is empty
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 (Tank 1)");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
    }
}