import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it constructs Arena and returns cleanly
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winner id should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "List of tanks should not be null");
        assertEquals(2, tanks.size(), "Default fixture should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);  // Tank 1 turns south
        arena.moveForward(1);
        
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Tank 1 should be non-null after reset");
        assertEquals(1, tank.getX(), "X coordinate should be 1");
        assertEquals(1, tank.getY(), "Y coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        Main.Tank targetTank = arena.getTank(2);
        assertNotNull(targetTank, "Tank 2 should be non-null after reset");
        assertEquals(1, targetTank.getHealth(), "Health of Tank 2 after first hit should be 1");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        assertFalse(targetTank.isAlive(), "Tank 2 should be dead after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after defeating Tank 2");
    }
}