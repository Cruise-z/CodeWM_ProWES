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

        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});

        // Construct a fresh Arena
        Main.Arena arena = new Main.Arena();

        // Assert that winnerId is -1 and there are exactly 2 tanks
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at the start");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at the start");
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

        // Create a fresh Arena and reset it to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1 and turn it to face SOUTH
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getId(), "Tank id should be 1");
        assertEquals(1, tank1.getX(), "Initial x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Initial y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Initial direction should be EAST");

        // Turn Tank 1 right to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Direction should now be SOUTH after turning right");

        // Attempt to move Tank 1 forward into obstacle at (1,2)
        arena.moveForward(1);

        // Assert that Tank 1's position has not changed
        assertEquals(1, tank1.getX(), "x-coordinate should remain 1 after blocked move");
        assertEquals(1, tank1.getY(), "y-coordinate should remain 1 after blocked move");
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

        // Create a fresh Arena and reset it to default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Get Tank 1 and Tank 2
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        // Initial health and position checks
        assertEquals(2, tank1.getHealth(), "Tank 1 health should be 2 initially");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive initially");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should be 2 initially");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive initially");

        // Fire from Tank 1 towards Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after firing");

        // Advance the game state by 3 ticks to allow projectile to reach Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Assert that Tank 2 took damage and projectile was removed
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after taking damage");
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive after health drops to 0");
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 as Tank 2 was destroyed");
    }
}