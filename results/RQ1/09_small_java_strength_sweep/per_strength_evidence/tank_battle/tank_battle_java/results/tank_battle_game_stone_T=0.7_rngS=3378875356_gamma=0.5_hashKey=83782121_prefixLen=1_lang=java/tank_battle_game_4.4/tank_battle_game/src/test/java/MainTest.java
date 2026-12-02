import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        Main.main(new String[]{}); // Call main to ensure no exceptions
        Main.Arena arena = new Main.Arena(); // Construct fresh Arena
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial tanks list should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena(); // Construct fresh Arena
        arena.reset(); // Reset to default state

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Initial X of Tank 1 should be 1");
        assertEquals(1, tank1.getY(), "Initial Y of Tank 1 should be 1");

        arena.turnRight(1); // Tank 1 faces SOUTH
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should face SOUTH");

        arena.moveForward(1); // Attempt to move forward into obstacle at (1, 2)
        assertEquals(1, tank1.getX(), "X position should remain 1");
        assertEquals(1, tank1.getY(), "Y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena(); // Construct fresh Arena
        arena.reset(); // Reset to default state

        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(2, tank1.getHealth(), "Initial health of Tank 1 should be 2");
        assertEquals(2, tank2.getHealth(), "Initial health of Tank 2 should be 2");

        // First shot hits Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should exist");

        // Advance projectile three steps to hit tank
        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        assertEquals(1, tank2.getHealth(), "Tank 2 health should drop to 1");
        assertEquals(1, arena.getProjectiles().size(), "Projectile should remain until hitting the tank");
        assertTrue(tank2.isAlive(), "Tank 2 should remain alive");

        assertEquals(-1, arena.getWinnerId(), "No winner declared yet");

        // Second shot destroys Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should exist");

        // Advance projectile three steps to hit tank
        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        assertEquals(0, tank2.getHealth(), "Tank 2 health should drop to 0");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 declared winner");

        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain");
    }
}