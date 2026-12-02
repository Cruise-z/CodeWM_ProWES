
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Test entry point behavior and initial state after creating a fresh Arena
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at reset");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Tank list should be non-null");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
        for (Main.Tank tank : tanks) {
            assertTrue(tank.getHealth() == 2, "Each tank should have health 2 at reset");
            assertTrue(tank.isAlive(), "Each tank should be alive at reset");
        }
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test moving a tank into an obstacle and ensuring position does not change
        Main.Arena arena = new Main.Arena();
        arena.reset();
        int tankId = 1;  // Tank 1 starts at (1, 1), facing EAST
        arena.turnRight(tankId);  // Now facing SOUTH
        arena.moveForward(tankId);  // Move forward into obstacle at (1, 2)
        Main.Tank tank = arena.getTank(tankId);
        assertNotNull(tank, "Tank should be non-null");
        assertEquals(1, tank.getX(), "Tank x-coordinate should be unchanged");
        assertEquals(1, tank.getY(), "Tank y-coordinate should be unchanged");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile travel and damaging tanks until a winner is determined
        Main.Arena arena = new Main.Arena();
        arena.reset();
        int tankIdAttacker = 1;  // Tank 1 starts at (1, 1), facing EAST
        int tankIdTarget = 2;   // Tank 2 starts at (5, 1), facing WEST
        arena.fire(tankIdAttacker);  // Fire projectile towards Tank 2
        for (int i = 0; i < 3; i++) {  // Advance projectile to hit Tank 2
            arena.tick();
        }
        Main.Tank targetTank = arena.getTank(tankIdTarget);
        assertNotNull(targetTank, "Tank should be non-null");
        assertEquals(1, targetTank.getHealth(), "Tank 2 should have health 1 after first hit");

        arena.projectiles.clear();  // Clear previous projectile
        arena.fire(tankIdAttacker);  // Fire another projectile towards Tank 2
        for (int i = 0; i < 3; i++) {  // Advance projectile to hit Tank 2 again
            arena.tick();
        }
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after hitting tank again");

        targetTank = arena.getTank(tankIdTarget);
        assertNotNull(targetTank, "Tank should be non-null");
        assertFalse(targetTank.isAlive(), "Tank 2 should be destroyed after second hit");

        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Winner should be Tank 1");
    }
}