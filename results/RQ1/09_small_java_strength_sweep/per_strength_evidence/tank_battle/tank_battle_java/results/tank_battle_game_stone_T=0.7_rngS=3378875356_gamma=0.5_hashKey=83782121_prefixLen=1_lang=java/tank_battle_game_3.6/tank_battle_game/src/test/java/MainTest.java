import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        Main main = new Main();
        Main.Arena arena = new Main.Arena();

        // Calls:
        // - A02: new Main.Arena().
        // - A13: arena.getWinnerId().
        // - A10: arena.getTanks().

        // Expected:
        // - No exception thrown by main.
        // - getWinnerId() returns -1.
        // - getTanks().size() returns 2.

        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial number of tanks should be 2");

        // Additional checks:
        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Tank 1 should exist");
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "Tank 1 direction should be EAST");
        assertEquals(2, tank1.getX(), "Tank 1 x position should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 y position should be 1");
        assertTrue(tank1.isAlive(), "Tank 1 should be alive");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should exist");
        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Tank 2 direction should be WEST");
        assertEquals(5, tank2.getX(), "Tank 2 x position should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 y position should be 1");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive");

        assertEquals(0, arena.getProjectiles().size(), "Initial number of projectiles should be 0");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - A06: arena.turnRight(1) to face SOUTH.
        // - A07: arena.moveForward(1) attempts to move into (1,2).
        // - A11/A17/A18: arena.getTank(1).getX()/getY().

        // Expected:
        // - getX() == 1, getY() == 1 (unchanged).

        assertEquals(1, arena.getTank(1).getDirection(), "Tank 1 direction should initially be EAST");
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x position should initially be 1");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y position should initially be 1");

        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 direction should now be SOUTH");

        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x position should remain 1");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // - A02: new Main.Arena().
        // - A03: arena.reset().
        // - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().

        // Expected:
        // - After first hit: Tank 2 health == 1; projectiles size == 0.
        // - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.

        assertEquals(2, arena.getProjectile(2).getHealth(), "Tank 2 health should initially be 2");

        // First shot
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should exist");

        arena.tick();
        assertEquals(2, arena.getProjectiles().get(0).getX(), "Projectile x position should now be 2");

        arena.tick();
        assertEquals(3, arena.getProjectiles().get(0).getX(), "Projectile x position should now be 3");

        arena.tick();
        assertEquals(5, arena.getProjectiles().get(0).getX(), "Projectile x position should now be 5");
        assertEquals(1, arena.getProjectile(2).getHealth(), "Tank 2 health should now be 1");
        assertEquals(1, arena.getProjectiles().size(), "Projectile should exist");

        // Second shot
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should exist");

        arena.tick();
        assertEquals(2, arena.getProjectiles().get(0).getX(), "Projectile x position should now be 2");

        arena.tick();
        assertEquals(3, arena.getProjectiles().get(0).getX(), "Projectile x position should now be 3");

        arena.tick();
        assertEquals(5, arena.getProjectiles().get(0).getX(), "Projectile x position should now be 5");
        assertEquals(1, arena.getProjectiles().get(0).getY(), "Projectile y position should now be 1");
        assertEquals(1, arena.getProjectile(2).getHealth(), "Tank 2 health should now be 1");
        assertFalse(arena.getProjectile(2).isAlive(), "Tank 2 should now be dead");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should now be the winner");

        assertEquals(0, arena.getProjectiles().size(), "No projectiles should exist");
    }
}