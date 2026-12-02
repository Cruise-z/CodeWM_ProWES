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

        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Initial x position should be 1");
        assertEquals(1, tank.getY(), "Initial y position should be 1");

        arena.turnRight(1); // Change direction to SOUTH
        tank = arena.getTank(1);
        assertEquals(Main.Direction.SOUTH, tank.getDirection(), "Direction should change to SOUTH");

        arena.moveForward(1); // Attempt to move forward into obstacle
        tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "X position should remain 1");
        assertEquals(1, tank.getY(), "Y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena(); // Construct fresh Arena
        arena.reset(); // Reset to default state

        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(2, tank1.getHealth(), "Initial health for Tank 1 should be 2");
        assertEquals(2, tank2.getHealth(), "Initial health for Tank 2 should be 2");

        arena.fire(1); // Fire from tank 1
        for (int i = 0; i < 3; ++i) { // Advance projectile across empty space
            arena.tick();
        }
        assertEquals(1, tank1.getX(), "Tank 1 x position should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y position should remain 1");
        assertEquals(5, tank2.getX(), "Tank 2 x position should remain 5");
        assertEquals(1, tank2.getY(), "Tank 2 y position should remain 1");
        assertEquals(1, arena.getProjectiles().size(), "One active projectile should exist");

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        assertEquals(2, tank1.getHealth(), "Tank 1 health should remain 2 after tick");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should remain 2 after tick");

        arena.fire(1); // Fire from tank 1 again
        for (int i = 0; i < 3; ++i) { // Advance projectile into tank 2
            arena.tick();
        }
        assertEquals(1, arena.getProjectiles().size(), "One active projectile should exist");

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        assertEquals(2, tank1.getHealth(), "Tank 1 health should remain 2 after tick");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should drop to 1");

        assertEquals(1, arena.getProjectiles().size(), "One active projectile should exist");

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        assertEquals(2, tank1.getHealth(), "Tank 1 health should remain 2 after tick");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should remain 1");

        arena.fire(1); // Fire from tank 1 to deal final blow
        for (int i = 0; i < 3; ++i) { // Advance projectile into tank 2
            arena.tick();
        }
        assertEquals(1, arena.getProjects().size(), "One active projectile should exist");

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        assertEquals(2, tank1.getHealth(), "Tank 1 health should remain 2 after tick");
        assertEquals(0, tank2.getHealth(), "Tank 2 health should drop to 0 after final hit");
        assertFalse(tank2.isAlive(), "Tank 2 should no longer be alive");

        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");

        assertEquals(0, arena.getProjectiles().size(), "No active projectiles should remain");
    }
}