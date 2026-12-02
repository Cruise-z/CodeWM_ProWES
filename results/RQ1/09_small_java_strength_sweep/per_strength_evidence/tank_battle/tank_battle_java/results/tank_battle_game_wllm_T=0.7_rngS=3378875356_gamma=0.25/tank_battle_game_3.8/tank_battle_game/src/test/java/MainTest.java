
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A13 = public int getWinnerId()
        // A10 = public java.util.List<Main.Tank> getTanks()
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        
        // Verify winner id is -1 initially
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 initially");

        // Verify there are two tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be 2 tanks");
    }

    @Test
    void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        // A07 = public void moveForward(int tankId)
        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which is into an obstacle
        arena.moveForward(1);

        // Verify Tank 1 is still at the same position
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1 after blocked movement");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1 after blocked movement");
    }

    @Test
    void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A08 = public void fire(int tankId)
        // A09 = public void tick()
        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A21 = public boolean isAlive()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        // A13 = public int getWinnerId()
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First shot to damage Tank 2
        arena.fire(1); // Projectile from Tank 1 towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile 3 steps to collide with Tank 2
        }

        // Verify Tank 2 health is reduced by 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        assertFalse(tank2.isAlive(), "Tank 2 is expected to be dead");
        assertTrue(arena.getProjectiles().isEmpty(), "No projectiles should remain after collision");

        // Verify no winner yet
        assertEquals(-1, arena.getWinnerId(), "No winner yet");

        // Reset and take another shot to destroy Tank 2
        arena.reset();

        // First shot to damage Tank 2
        arena.fire(1); // Projectile from Tank 1 towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile 3 steps to collide with Tank 2
        }

        // Verify Tank 2 health is reduced by 1
        tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");

        // Second shot to destroy Tank 2
        arena.fire(1); // Projectile from Tank 1 towards Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectile 3 steps to collide with Tank 2
        }

        // Verify Tank 2 is destroyed and Tank 1 is declared as the winner
        assertFalse(tank2.isAlive(), "Tank 2 is expected to be dead");
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1 after destroying Tank 2");
        assertTrue(arena.getProjectiles().isEmpty(), "No projectiles should remain after all hits");
    }
}