import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02
        arena = new Main.Arena();
        
        // A13 = public int getWinnerId()
        int winnerId = arena.getWinnerId();
        assertEquals(-1, winnerId, "Expected winnerId to be -1 at the start of the game.");

        // A10 = public java.util.List<Main.Tank> getTanks()
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Expected exactly 2 tanks at the start of the game.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        arena = new Main.Arena();
        
        // A03 = public void reset()
        arena.reset();

        // A06 = public void turnRight(int tankId) to face SOUTH
        arena.turnRight(1);

        // A07 = public void moveForward(int tankId) attempts to move into (1,2)
        arena.moveForward(1);

        // A11/A17/A18: arena.getTank(1).getX()/getY()
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Expected tank 1 x-coordinate to be 1 after attempting invalid move.");
        assertEquals(1, tank.getY(), "Expected tank 1 y-coordinate to be 1 after attempting invalid move.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        arena = new Main.Arena();
        
        // A03 = public void reset()
        arena.reset();

        // First attack: A08: arena.fire(1); then A09: arena.tick() three times
        arena.fire(1);
        arena.tick(); // Projectile moves to (2,1)
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile moves to (4,1)

        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Expected tank 2 health to be 1 after first hit.");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after first hit.");

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times
        arena.fire(1);
        arena.tick(); // Projectile moves to (2,1)
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile moves to (4,1)

        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        assertEquals(false, tank2.isAlive(), "Expected tank 2 to be dead after second hit.");
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Expected tank 1 to be the winner after destroying tank 2.");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after second hit.");
    }
}