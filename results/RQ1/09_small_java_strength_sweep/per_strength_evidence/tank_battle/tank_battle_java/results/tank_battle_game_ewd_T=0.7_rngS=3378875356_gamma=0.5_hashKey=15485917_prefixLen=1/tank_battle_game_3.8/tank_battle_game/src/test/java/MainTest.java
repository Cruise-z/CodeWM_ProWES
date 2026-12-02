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
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);
        int xAfterMovement = tank.getX();
        int yAfterMovement = tank.getY();

        // Expected
        assertEquals(1, xAfterMovement, "Tank 1 should still be at x-coordinate 1 after attempting blocked move");
        assertEquals(1, yAfterMovement, "Tank 1 should still be at y-coordinate 1 after attempting blocked move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and moves the projectile to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectilesAfterFirstAttack = arena.getProjectiles();

        // Expected after first attack
        assertEquals(1, tank2.getHealth(), "Health of Tank 2 after first hit should be 1");
        assertTrue(projectilesAfterFirstAttack.isEmpty(), "Projectiles should be removed after hitting tank");

        // Second attack: Tank 1 fires again and moves the projectile to Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAliveAfterSecondAttack = tank2.isAlive();
        List<Main.Projectile> projectilesAfterSecondAttack = arena.getProjectiles();
        int winnerId = arena.getWinnerId();

        // Expected after second attack
        assertFalse(tank2IsAliveAfterSecondAttack, "Tank 2 should be destroyed after second hit");
        assertTrue(projectilesAfterSecondAttack.isEmpty(), "Projectiles should be removed after hitting tank");
        assertEquals(1, winnerId, "Winner id should be 1 as tank 1 is the survivor");
    }
}