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
        assertEquals(-1, arena.getWinnerId(), "Winner id should be -1 at reset");

        // Assert getTanks().size() returns 2
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at reset");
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
        arena.turnRight(1); // A06: turnRight(1)

        // Move Tank 1 forward (should be blocked by obstacle at (1,2))
        arena.moveForward(1); // A07: moveForward(1)

        // Assert position remains (1,1)
        Main.Tank tank = arena.getTank(1); // A11: getTank(1)
        assertEquals(1, tank.getX(), "Tank 1 x-coordinate should remain 1"); // A17: getX()
        assertEquals(1, tank.getY(), "Tank 1 y-coordinate should remain 1"); // A18: getY()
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

        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1); // A08: fire(1)
        arena.tick();  // A09: tick()
        arena.tick();  // A09: tick()
        arena.tick();  // A09: tick()

        // Assert: After first hit: Tank 2 health == 1; projectiles size == 0.
        Main.Tank tank2 = arena.getTank(2); // A11: getTank(2)
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1"); // A20: getHealth()
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after hitting tank"); // A12: getProjectiles()

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        arena.fire(1); // A08: fire(1)
        arena.tick();  // A09: tick()
        arena.tick();  // A09: tick()
        arena.tick();  // A09: tick()

        // Assert: After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed"); // A21: isAlive()
        assertEquals(1, arena.getWinnerId(), "Winner id should be 1"); // A13: getWinnerId()
        assertEquals(0, arena.getProjectiles().size(), "Projectiles list should be empty after second hit"); // A12: getProjectiles()
    }
}