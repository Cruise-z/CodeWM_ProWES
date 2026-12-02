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

        // Tank 1 at (1,1), facing EAST. Turn RIGHT to face SOUTH.
        // A06 = public void turnRight(int tankId)
        arena.turnRight(1);

        // Attempt to move forward into (1,2), which is an obstacle.
        // A07 = public void moveForward(int tankId)
        arena.moveForward(1);

        // A11/A17/A18 = public Main.Tank getTank(int tankId)/getX()/getY()
        Main.Tank tank = arena.getTank(1);
        assertEquals(1, tank.getX(), "Expected Tank 1's x-coordinate to be 1.");
        assertEquals(1, tank.getY(), "Expected Tank 1's y-coordinate to be 1.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        arena = new Main.Arena();
        
        // A03 = public void reset()
        arena.reset();

        // First attack: Fire from Tank 1, projectile spawned at (2,1)
        // A08 = public void fire(int tankId)
        arena.fire(1);

        // A09 = public void tick()
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile moves to (4,1)
        arena.tick(); // Projectile moves to (5,1) and hits Tank 2

        // A11/A20 = public Main.Tank getTank(int tankId)/getHealth()
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Expected Tank 2's health to be 1 after first hit.");

        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after collision.");

        // Second attack: Fire again from Tank 1, projectile spawned at (2,1)
        arena.fire(1);

        // A09 = public void tick()
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile moves to (4,1)
        arena.tick(); // Projectile moves to (5,1) and hits Tank 2

        // A11/A21 = public Main.Tank getTank(int tankId)/isAlive()
        assertFalse(tank2.isAlive(), "Expected Tank 2 to be destroyed after second hit.");

        // A13 = public int getWinnerId()
        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Expected Tank 1 to be the winner after destroying Tank 2.");

        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Expected no remaining projectiles after collision.");
    }
}