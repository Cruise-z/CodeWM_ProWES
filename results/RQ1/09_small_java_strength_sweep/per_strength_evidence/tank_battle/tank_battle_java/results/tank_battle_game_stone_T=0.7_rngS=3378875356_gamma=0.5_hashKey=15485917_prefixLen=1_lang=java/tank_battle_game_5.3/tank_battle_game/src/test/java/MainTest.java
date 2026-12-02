import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(arena.getWinnerId(), -1, "Initial winner id should be -1.");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Should have a non-null list of tanks");
        assertEquals(tanks.size(), 2, "Should have two tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Should have a non-null tank with id 1.");
        assertEquals(1, tank.getX(), "X coordinate should be 1.");
        assertEquals(1, tank.getY(), "Y coordinate should be 1.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        Main.Tank targetTank = arena.getTank(2);
        assertNotNull(targetTank, "Should have a non-null tank with id 2 after firing from 1.");
        assertEquals(1, targetTank.getHealth(), "Health of target tank 2 after one hit should be 1.");

        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Should have a non-null list of projectiles");
        assertTrue(projectiles.isEmpty(), "Projectiles should be removed after hitting the tank.");

        assertFalse(targetTank.isAlive(), "Target tank 2 after being hit twice is expected to be alive.");
        assertEquals(1, arena.getWinnerId(), "Expected winner id should be 1.");
    }
}