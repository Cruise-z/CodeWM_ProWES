import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        // Calls: A01: Main.main(new String[]{}). A02: new Main.Arena(). A13: arena.getWinnerId(). A10: arena.getTanks().
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected: No exception thrown by main. getWinnerId() returns -1. getTanks().size() returns 2.
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls: A06: arena.turnRight(1) to face SOUTH. A07: arena.moveForward(1) attempts to move into (1,2).
        //        A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank = arena.getTank(1);
        int newX = tank.getX();
        int newY = tank.getY();

        // Expected: getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, newX, "X position should remain 1");
        assertEquals(1, newY, "Y position should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        int projectileCountAfterFirstHit = arena.getProjectiles().size();

        // Expected: After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, healthAfterFirstHit, "Tank 2 health should be reduced to 1");
        assertEquals(0, projectileCountAfterFirstHit, "Projectile should be removed after collision");

        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean isTank2AliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        int projectileCountAfterSecondHit = arena.getProjectiles().size();

        // Expected: After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(isTank2AliveAfterSecondHit, "Tank 2 should be destroyed after second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Tank 1 should be the winner");
        assertEquals(0, projectileCountAfterSecondHit, "Projectile should be removed after collision");
    }
}