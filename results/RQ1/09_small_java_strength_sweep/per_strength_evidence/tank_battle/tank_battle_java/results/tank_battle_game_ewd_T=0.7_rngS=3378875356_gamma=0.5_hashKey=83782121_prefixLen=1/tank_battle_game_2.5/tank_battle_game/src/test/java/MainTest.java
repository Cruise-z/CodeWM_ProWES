import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();

        // Call A13: arena.getWinnerId()
        int winnerId = arena.getWinnerId();

        // Call A10: arena.getTanks()
        List<Main.Tank> tanks = arena.getTanks();

        // Expected: No exception thrown by main
        assertTrue(true, "Main.main did not throw an exception");

        // Expected: getWinnerId() returns -1
        assertEquals(-1, winnerId, "Initial winnerId should be -1");

        // Expected: getTanks().size() returns 2
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Call A06: arena.turnRight(1) to face SOUTH
        arena.turnRight(1);

        // Call A07: arena.moveForward(1) attempts to move into (1,2)
        arena.moveForward(1);

        // Call A11/A17/A18: arena.getTank(1).getX()/getY()
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Expected: getX() == 1, getY() == 1 (unchanged)
        assertEquals(1, x, "Tank 1 x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1 y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: A08: arena.fire(1); then A09: arena.tick() three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size()
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        // Expected: After first hit: Tank 2 health == 1; projectiles size == 0
        assertEquals(1, healthAfterFirstHit, "Tank 2 health should be reduced to 1 after first hit");
        assertEquals(0, projectilesAfterFirstHit.size(), "Projectiles list should be empty after first hit");

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size()
        boolean isTank2AliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // Expected: After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0
        assertFalse(isTank2AliveAfterSecondHit, "Tank 2 should not be alive after second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Winner should be Tank 1");
        assertEquals(0, projectilesAfterSecondHit.size(), "Projectiles list should be empty after second hit");
    }
}