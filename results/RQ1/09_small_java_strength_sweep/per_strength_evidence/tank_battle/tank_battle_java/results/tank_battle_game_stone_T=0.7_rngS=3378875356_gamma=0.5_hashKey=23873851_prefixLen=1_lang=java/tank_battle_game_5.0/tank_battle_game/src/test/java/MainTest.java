import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
    }

    @Test
    public void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A10 = public java.util.List<Main.Tank> getTanks()
        // A13 = public int getWinnerId()

        // Calling Main.main without effect on this test
        Main.main(new String[]{});

        // Construct fresh arena via A02
        arena = new Main.Arena();

        // Expect no side effects, fresh arena with correct state
        assertEquals(2, arena.getTanks().size(), "There should be two tanks in the default fixture.");
        assertEquals(-1, arena.getWinnerId(), "No winner at initial state.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        // A07 = public void moveForward(int tankId)
        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()

        // Reset to default
        arena.reset();

        // Initial state: Tank 1 is at (1,1) and facing east
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Initial X coordinate should be 1.");
        assertEquals(1, tank1.getY(), "Initial Y coordinate should be 1.");
        
        // Turning tank 1 right to south
        arena.turnRight(1);
        tank1 = arena.getTank(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should be facing south.");

        // Attempt to move forward, which should block due to obstacle at (1,2)
        arena.moveForward(1);
        tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Position x should remain 1 after attempted movement into obstacle.");
        assertEquals(1, tank1.getY(), "Position y should remain 1 after attempted movement into obstacle.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A08 = public void fire(int tankId)
        // A09 = public void tick()
        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A21 = public boolean isAlive()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        // A13 = public int getWinnerId()

        // Reset to default
        arena.reset();

        // Initial state: Both tanks are with full health
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(2, tank2.getHealth(), "Initial tank 2 health should be 2.");
        
        // Tank 1 fires at tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check tank 2 has taken 1 point of damage
        tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2 should take 1 point of damage after being hit.");
        assertEquals(0, projectiles.size(), "Projectile should be removed after collision.");

        // Tank 1 fires at tank 2 again
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Check tank 2 has taken final damage and tank 1 wins
        tank2 = arena.getTank(2);
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> remainingProjectiles = arena.getProjectiles();
        assertEquals(0, tank2.getHealth(), "Tank 2 final damage should bring tank 2 down to 0 health.");
        assertEquals(false, tank2.isAlive(), "Tank 2 should be dead with 0 health.");
        assertEquals(1, winnerId, "WinnerId should be 1 after tank 2 destruction.");
        assertEquals(0, remainingProjectiles.size(), "No projectiles should remain after collision and removal.");
    }
}