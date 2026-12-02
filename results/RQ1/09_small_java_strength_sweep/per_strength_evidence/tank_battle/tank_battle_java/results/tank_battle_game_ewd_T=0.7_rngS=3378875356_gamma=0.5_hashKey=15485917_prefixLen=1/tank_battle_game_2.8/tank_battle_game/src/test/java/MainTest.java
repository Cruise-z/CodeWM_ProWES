import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected
        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertEquals(2, tanks.size(), "Arena should have 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1);  // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move forward into (1,2) obstacle
        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected
        assertEquals(1, x, "Tank 1 x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and hits Tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Calls and observations after first attack
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstAttack = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstAttack = arena.getProjectiles();

        // Expected after first attack
        assertEquals(1, healthAfterFirstAttack, "Tank 2 health should be reduced to 1 after first hit");
        assertTrue(projectilesAfterFirstAttack.isEmpty(), "Projectiles list should be empty after resolving collision");

        // Second attack: Tank 1 fires again and destroys Tank 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Calls and observations after second attack
        boolean tank2IsAlive = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondAttack = arena.getProjectiles();

        // Expected after second attack
        assertFalse(tank2IsAlive, "Tank 2 should be destroyed");
        assertEquals(1, winnerId, "Winner id should be 1");
        assertTrue(projectilesAfterSecondAttack.isEmpty(), "Projectiles list should be empty after resolving collision");
    }
}