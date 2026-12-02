import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls: A01: Main.main(new String[]{}); A02: new Main.Arena(); A13: arena.getWinnerId(); A10: arena.getTanks()
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected: No exception thrown by main; getWinnerId() returns -1; getTanks().size() returns 2
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Calls: A02: new Main.Arena(); A03: arena.reset(); A06: arena.turnRight(1); A07: arena.moveForward(1); A11/A17/A18: arena.getTank(1).getX()/getY()
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);  // Turn Tank 1 to face SOUTH
        arena.moveForward(1);  // Attempt to move Tank 1 forward

        Main.Tank tank = arena.getTank(1);
        int x = tank.getX();
        int y = tank.getY();

        // Expected: getX() == 1, getY() == 1 (unchanged)
        assertEquals(1, x, "X coordinate of Tank 1 should remain 1");
        assertEquals(1, y, "Y coordinate of Tank 1 should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Calls: A02: new Main.Arena(); A03: arena.reset(); A08: arena.fire(1); A09: arena.tick() three times; A11/A20: arena.getTank(2).getHealth(); A12: arena.getProjectiles().size(); A08: arena.fire(1); A09: arena.tick() three times; A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(); A12: arena.getProjectiles().size()
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        int projectileSizeAfterFirstHit = arena.getProjectiles().size();

        // Expected: After first hit: Tank 2 health == 1; projectiles size == 0
        assertEquals(1, healthAfterFirstHit, "Health of Tank 2 after first hit should be 1");
        assertEquals(0, projectileSizeAfterFirstHit, "Projectiles list size after first hit should be 0");

        // Second attack
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean isAliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        int projectileSizeAfterSecondHit = arena.getProjectiles().size();

        // Expected: After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0
        assertFalse(isAliveAfterSecondHit, "Tank 2 should not be alive after second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Winner id should be 1 after second hit");
        assertEquals(0, projectileSizeAfterSecondHit, "Projectiles list size after second hit should be 0");
    }
}