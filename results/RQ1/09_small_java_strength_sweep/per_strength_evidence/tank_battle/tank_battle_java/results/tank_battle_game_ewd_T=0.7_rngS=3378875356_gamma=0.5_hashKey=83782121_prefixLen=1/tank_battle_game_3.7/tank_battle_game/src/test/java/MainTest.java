import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void testMainEntry() {
        // Constructing Arena via A02
        Main.Arena arena = new Main.Arena();

        // Testing winnerId via A13
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");

        // Testing tanks via A10
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");

        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);

        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should be 1");
        assertEquals(Main.Direction.EAST.name(), tank1.getDirection(), "Tank 1 direction should be EAST");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should be 2");

        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 X coordinate should be 5");
        assertEquals(1, tank2.getY(), "Tank 2 Y coordinate should be 1");
        assertEquals(Main.Direction.WEST.name(), tank2.getDirection(), "Tank 2 direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Tank 2 health should be 2");

        assertTrue(tank1.isAlive(), "Tank 1 should be alive initially");
        assertTrue(tank2.isAlive(), "Tank 2 should be alive initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 right from EAST to SOUTH via A06
        arena.turnRight(1);

        // Move Tank 1 forward, attempting to move into (1, 2) which is an obstacle via A07
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);

        // Testing Tank 1 position unchanged via A11, A17, and A18
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Fire from Tank 1 towards Tank 2 via A08
        arena.fire(1);

        // Advance projectile three ticks via A09
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Testing Tank 2 health reduced to 1 and projectile removed via A11 and A20
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should remain 2");

        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 X coordinate should remain 5");
        assertEquals(1, tank2.getY(), "Tank 2 Y coordinate should remain 1");
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");

        assertEquals(0, projectiles.size(), "No projectiles should remain after collision");

        // Fire from Tank 1 towards Tank 2 again
        arena.fire(1);

        // Advance projectile three ticks via A09
        arena.tick();
        arena.tick();
        arena.tick();

        tank1 = arena.getTank(1);
        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();

        // Testing Tank 2 destroyed, winnerId set to 1, and projectile removed via A11, A21, and A13
        assertEquals(2, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1");
        assertEquals(2, tank1.getHealth(), "Tank 1 health should remain 2");

        assertEquals(2, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(5, tank2.getX(), "Tank 2 X coordinate should remain 5");
        assertEquals(1, tank2.getY(), "Tank 2 Y coordinate should remain 1");
        assertFalse(tank2.isAlive(), "Tank 2 should not be alive");

        assertEquals(1, arena.getWinnerId(), "Winner ID should now be Tank 1");

        assertEquals(0, projectiles.size(), "No projectiles should remain after collision");
    }
}