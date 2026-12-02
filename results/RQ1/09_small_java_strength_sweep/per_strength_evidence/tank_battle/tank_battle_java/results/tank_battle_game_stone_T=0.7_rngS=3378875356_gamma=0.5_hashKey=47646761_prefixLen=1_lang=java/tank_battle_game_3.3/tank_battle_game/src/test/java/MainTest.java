import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        Main.main(new String[]{});
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        // Verify initial winnerId is -1
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        // Verify initial tanks size is 2
        assertEquals(2, arena.getTanks().size(), "Initial tanks size should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Create and reset arena to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        // Turn tank 1 to face SOUTH
        arena.turnRight(1);
        arena.turnRight(1);
        // Move tank 1 forward which is blocked by obstacle at (1,2)
        arena.moveForward(1);
        // Verify that position of tank 1 did not change
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Create and reset arena to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();
        // First attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        // Verify that Tank 2's health has dropped to 1 and projectile is gone
        Main.Tank tank = arena.getTank(2);
        assertEquals(1, tank.getHealth(), "Tank 2 health should be 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after first hit");

        // Second attack from Tank 1 to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        // Verify that Tank 2 is destroyed and Tank 1 is the winner
        assertEquals(false, tank.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(0, arena.getTank(2).getHealth(), "Tank 2 health should be 0 after second hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");
    }
}