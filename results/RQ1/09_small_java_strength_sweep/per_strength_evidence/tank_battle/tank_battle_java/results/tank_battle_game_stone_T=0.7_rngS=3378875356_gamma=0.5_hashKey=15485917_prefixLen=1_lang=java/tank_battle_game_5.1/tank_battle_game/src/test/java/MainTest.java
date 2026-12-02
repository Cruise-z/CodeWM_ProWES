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
        
        // First attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank targetTank = arena.getTank(2);
        assertNotNull(targetTank, "Should have a non-null tank with id 2 after firing from 1.");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertNotNull(projectiles, "Should have a non-null list of projectiles");
        assertEquals(0, projectiles.size(), "Projectiles should be removed after hitting the wall or a target");

        assertFalse(targetTank.isAlive(), "Target tank 2 should be alive.");
        assertEquals(targetTank.getHealth(), 0, "Health of target tank 2 should be 0");

        // Check for winner
        assertFalse(targetTank.isAlive(), "Target tank 2 should be alive.");
        Main.Tank remainingTank = arena.getTank(1);
        assertNotNull(remainingTank, "Should have a non-null tank with id 1.");
        List<Main.Tank> aliveTanks = arena.getAliveTanks();  // Hypothetical helper method needed to be public
        assertNotNull(aliveTanks, "Should have a non-null list of alive tanks");
        assertEquals(1, aliveTanks.size(), "Should have 1 surviving tank.");

        int winner = arena.getWinnerId();
        assertEquals(1, winner, "Remaining tank with id 1 should be the winner.");
    }
}