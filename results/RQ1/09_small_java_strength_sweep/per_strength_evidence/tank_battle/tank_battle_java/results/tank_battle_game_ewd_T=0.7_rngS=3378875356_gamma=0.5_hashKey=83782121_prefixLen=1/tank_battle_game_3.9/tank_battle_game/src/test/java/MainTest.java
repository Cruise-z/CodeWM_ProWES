import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1); // Change direction to SOUTH
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Tank 1 x position should remain 1");
        assertEquals(1, tank.getY(), "Tank 1 y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First hit
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        Main.Tank tank = arena.getTank(2);
        assertEquals(1, tank.getHealth(), "Tank 2 health should be reduced to 1");
        assertEquals(1, arena.getProjectiles().size(), "One projectile should remain");

        // Second hit
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        tank = arena.getTank(2);
        assertFalse(tank.isAlive(), "Tank 2 should not be alive");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain");
    }
}