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

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward into the obstacle at (1,2)
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();

        // Assert that Tank 1's position remains (1,1)
        assertEquals(1, tank1X, "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1Y, "Tank 1's y-coordinate should remain 1");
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

        // Fire a projectile from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game state by three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Get Tank 2's health and check if it is alive
        Main.Tank tank2 = arena.getTank(2);
        int tank2Health = tank2.getHealth();
        boolean tank2Alive = tank2.isAlive();

        // Assert that Tank 2's health is reduced to 1 and it is still alive
        assertEquals(1, tank2Health, "Tank 2's health should be reduced to 1 after one hit");
        assertTrue(tank2Alive, "Tank 2 should still be alive after one hit");

        // Assert that there are no projectiles left in the arena
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles left after the first hit");

        // Fire another projectile from Tank 1 towards Tank 2
        arena.fire(1);

        // Advance the game state by three ticks again
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Get Tank 2's updated health and check if it is alive
        tank2Health = tank2.getHealth();
        tank2Alive = tank2.isAlive();

        // Assert that Tank 2's health is reduced to 0 and it is destroyed
        assertEquals(0, tank2Health, "Tank 2's health should be reduced to 0 after two hits");
        assertFalse(tank2Alive, "Tank 2 should be destroyed after two hits");

        // Assert that there are no projectiles left in the arena
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles left after the second hit");

        // Assert that the winner id is set to Tank 1
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
    }
}