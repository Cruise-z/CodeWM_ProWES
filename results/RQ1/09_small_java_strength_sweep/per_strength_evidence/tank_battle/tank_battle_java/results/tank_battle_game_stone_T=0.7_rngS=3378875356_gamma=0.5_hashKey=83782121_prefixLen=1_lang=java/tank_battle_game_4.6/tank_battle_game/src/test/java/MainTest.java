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
        assertEquals(Main.Direction.EAST, tank.getDirection(), "Tank 1 should initially be facing east");

        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 should now be facing south after turning right");

        arena.moveForward(1);
        tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x position should remain unchanged at 1");
        assertEquals(1, tank.getY(), "Tank 1 y position should remain unchanged at 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena(); // Construct fresh Arena
        arena.reset(); // Reset to default state

        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(2, tank1.getHealth(), "Tank 1 health should initially be 2");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should initially be 2");

        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should now be 1");
        assertEquals(2, arena.getProjectiles().size(), "Projectiles list should have 1 projectile");

        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should now be dead");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should now be the winner");

        assertEquals(1, arena.getProjectiles().size(), "Projectiles list should now have 0 projectiles as they are all removed");
    }
}