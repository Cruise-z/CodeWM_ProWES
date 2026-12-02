import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A13 = public int getWinnerId()
        // A10 = public java.util.List<Main.Tank> getTanks()

        // Call the main method to ensure it constructs an Arena and returns without side effects
        Main.main(new String[]{});

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Check default state
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 initially");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks in the default fixture");

        // Check tank positions and health
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);

        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 initial X coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 initial Y coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 initial direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 initial health should be 2");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive initially");

        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 initial X coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 initial Y coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 initial direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 initial health should be 2");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive initially");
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

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Reset to default state
        arena.reset();

        // Get Tank 1
        Main.Tank tank1 = arena.getTank(1);

        // Tank 1 turns right (now facing SOUTH)
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 direction should be SOUTH after turning right");

        // Attempt to move forward into obstacle at (1,2)
        arena.moveForward(1);
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1 after attempting move into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1 after attempting move into obstacle");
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

        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Reset to default state
        arena.reset();

        // Fire a projectile from Tank 1
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after firing from Tank 1");

        // Tick three times to move the projectile towards Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2");
        
        // Check Tank 2's health and alive status
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after being hit once");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive after being hit once");

        // Fire another projectile from Tank 1
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "There should be 1 projectile after firing from Tank 1 again");

        // Tick three times to move the projectile towards Tank 2
        arena.tick();
        arena.tick();
        arena.tick();
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2 again");

        // Check Tank 2's health and alive status
        tank2 = arena.getTank(2);
        assertEquals(0, tank2.getHealth(), "Tank 2 health should be 0 after being hit twice");
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after being hit twice");

        // Check winner ID
        assertEquals(1, arena.getWinnerId(), "Winner ID should be 1 after Tank 2 is destroyed");
    }
}