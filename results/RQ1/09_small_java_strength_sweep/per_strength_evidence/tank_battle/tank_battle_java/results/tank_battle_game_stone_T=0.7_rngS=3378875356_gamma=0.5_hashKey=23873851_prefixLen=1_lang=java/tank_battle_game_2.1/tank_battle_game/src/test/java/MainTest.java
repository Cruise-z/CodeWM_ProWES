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

        // Call the main method to ensure it constructs an Arena without throwing exceptions
        Main.main(new String[]{});

        // Construct a fresh Arena to inspect its initial state
        Main.Arena arena = new Main.Arena();

        // Verify the default state of the Arena
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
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

        // Construct a fresh Arena and reset it to default state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 is at (1,1) facing EAST. Turn it to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 should be facing SOUTH after turning right");

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2)
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1 after attempted move into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1 after attempted move into obstacle");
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

        // Construct a fresh Arena and reset it to default state
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // After three ticks, the projectile should hit Tank 2, reducing its health to 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after being hit once");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after collision");

        // Tank 1 fires again at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // After another three ticks, the projectile should hit Tank 2 again, destroying it
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after being hit twice");
        assertEquals(1, arena.getWinnerId(), "WinnerId should be 1, as Tank 2 is destroyed");
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after collision");
    }
}