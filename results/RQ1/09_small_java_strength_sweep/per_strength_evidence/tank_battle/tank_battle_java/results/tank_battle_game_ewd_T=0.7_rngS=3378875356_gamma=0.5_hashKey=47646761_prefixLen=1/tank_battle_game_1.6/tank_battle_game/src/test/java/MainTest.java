import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A13 = public int getWinnerId()
        // A10 = public java.util.List<Main.Tank> getTanks()

        // Test entrypoint behavior
        Main.main(new String[]{});
        
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Assert getWinnerId() returns -1
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");

        // Assert getTanks().size() returns 2
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks initially");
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

        // Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        int tankId = 1;

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(tankId); // Now facing SOUTH

        // Move forward, attempting to enter obstacle at (1,2)
        arena.moveForward(tankId);

        // Assert position remains (1,1)
        Main.Tank tank = arena.getTank(tankId);
        assertEquals(1, tank.getX(), "Tank x-coordinate should remain 1");
        assertEquals(1, tank.getY(), "Tank y-coordinate should remain 1");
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

        // Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2

        // First attack: Fire from Tank 1 to Tank 2
        arena.fire(1); // Projectile spawned at (2,1)

        // Tick three times to move projectile to (5,1)
        arena.tick(); // Projectiles at (3,1)
        arena.tick(); // Projectiles at (4,1)
        arena.tick(); // Projectiles at (5,1)

        // Assert: Tank 2 health == 1; projectiles size == 0
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty");

        // Second attack: Fire from Tank 1 to Tank 2 again
        arena.fire(1); // Projectile spawned at (2,1)

        // Tick three times to move projectile to (5,1)
        arena.tick(); // Projectiles at (3,1)
        arena.tick(); // Projectiles at (4,1)
        arena.tick(); // Projectiles at (5,1)

        // Assert: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty");
    }
}