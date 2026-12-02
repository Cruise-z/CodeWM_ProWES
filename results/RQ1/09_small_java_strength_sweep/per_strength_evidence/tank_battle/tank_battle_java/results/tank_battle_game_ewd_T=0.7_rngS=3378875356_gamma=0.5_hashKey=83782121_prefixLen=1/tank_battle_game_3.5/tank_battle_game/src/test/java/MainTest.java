import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void testMainEntry() {
        // Constructing Arena via API call to ensure entrypoint correctness
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial tanks list should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);
        
        // Attempt to move forward into obstacle
        arena.moveForward(1);
        
        Main.Tank tank = arena.getTank(1);
        
        assertEquals(1, tank.getX(), "Tank 1 x position should remain 1");
        assertEquals(1, tank.getY(), "Tank 1 y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // First hit: Fire from Tank 1 towards Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        Main.Tank tank2 = arena.getTank(2);
        
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after one hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after collision");

        // Second hit: Fire from Tank 1 towards Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        tank2 = arena.getTank(2);
        
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after taking two hits");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should remain empty");
    }
}