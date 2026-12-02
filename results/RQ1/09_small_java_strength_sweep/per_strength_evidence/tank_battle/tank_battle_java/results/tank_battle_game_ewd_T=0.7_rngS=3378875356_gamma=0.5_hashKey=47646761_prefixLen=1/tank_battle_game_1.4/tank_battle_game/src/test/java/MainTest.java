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

        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward (should be blocked by obstacle at (1,2))
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank1 = arena.getTank(1);

        // Assert position remains (1,1)
        assertEquals(1, tank1.getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1's y-coordinate should remain 1");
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

        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires a projectile
        arena.fire(1);

        // Advance projectile 3 ticks (should hit Tank 2)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe: Health of Tank 2 and projectile list
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2's health should be reduced to 1 after first hit");
        assertEquals(0, arena.getProjectiles().size(), "Projectile list should be empty after hitting Tank 2");

        // Second attack: Tank 1 fires another projectile
        arena.fire(1);

        // Advance projectile 3 ticks (should destroy Tank 2)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe: Alive status of Tank 2, winnerId, and projectile list
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, arena.getProjectiles().size(), "Projectile list should be empty after second hit");
    }
}