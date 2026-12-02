import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main to ensure it runs without side effects
        Main.main(new String[]{});

        // Create a fresh Arena and check default state
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");

        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Arena should have 2 tanks initially");

        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(1, tank1.getId(), "First tank ID should be 1");
        assertEquals(1, tank1.getX(), "First tank x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "First tank y-coordinate should be 1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "First tank direction should be EAST");
        assertEquals(2, tank1.getHealth(), "First tank health should be 2");
        assertTrue(tank1.isAlive(), "First tank should be alive");

        assertEquals(2, tank2.getId(), "Second tank ID should be 2");
        assertEquals(5, tank2.getX(), "Second tank x-coordinate should be 5");
        assertEquals(1, tank2.getY(), "Second tank y-coordinate should be 1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Second tank direction should be WEST");
        assertEquals(2, tank2.getHealth(), "Second tank health should be 2");
        assertTrue(tank2.isAlive(), "Second tank should be alive");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn tank 1 to the south and try to move forward into an obstacle
        arena.turnRight(1);
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");

        // Verify that tank 1 is still facing south
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Tank 1 should still be facing SOUTH");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1");

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after hitting");

        // Second attack: Tank 1 fires again and destroys Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(0, tank2.getHealth(), "Tank 2 health should be reduced to 0");
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed");

        int winnerId = arena.getWinnerId();
        assertEquals(1, winnerId, "Tank 1 should be the winner");
    }
}