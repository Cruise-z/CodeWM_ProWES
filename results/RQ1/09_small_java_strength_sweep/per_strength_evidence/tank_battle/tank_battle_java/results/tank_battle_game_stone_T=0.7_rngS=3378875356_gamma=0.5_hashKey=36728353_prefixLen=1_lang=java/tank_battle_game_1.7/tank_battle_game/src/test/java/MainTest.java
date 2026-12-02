import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        // 2. Calls:
        //    - A01: Main.main(new String[]{}).
        //    - A02: new Main.Arena().
        //    - A13: arena.getWinnerId().
        //    - A10: arena.getTanks().
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();
        
        // 3. Expected:
        //    - No exception thrown by main.
        //    - getWinnerId() returns -1.
        //    - getTanks().size() returns 2.
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks initially");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // 2. Calls:
        //    - A02: new Main.Arena(). (already called in setup)
        //    - A03: arena.reset(). (already called in setup)
        //    - A06: arena.turnRight(1) to face SOUTH.
        //    - A07: arena.moveForward(1) attempts to move into (1,2).
        //    - A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);
        int tank1X = arena.getTank(1).getX();
        int tank1Y = arena.getTank(1).getY();

        // 3. Expected:
        //    - getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, tank1X, "Tank 1's x-coordinate should remain 1 after attempting to move into obstacle");
        assertEquals(1, tank1Y, "Tank 1's y-coordinate should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // 2. Calls:
        //    - A02: new Main.Arena(). (already called in setup)
        //    - A03: arena.reset(). (already called in setup)
        //    - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        int tank2HealthAfterFirstHit = arena.getTank(2).getHealth();
        int projectileSizeAfterFirstHit = arena.getProjectiles().size();

        //    - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean tank2IsAliveAfterSecondHit = arena.getTank(2).isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        int projectileSizeAfterSecondHit = arena.getProjectiles().size();

        // 3. Expected:
        //    - After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, tank2HealthAfterFirstHit, "Tank 2 health should be reduced to 1 after the first hit");
        assertEquals(0, projectileSizeAfterFirstHit, "Projectiles list should be empty after the first hit");

        //    - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(tank2IsAliveAfterSecondHit, "Tank 2 should be destroyed after the second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Winner should be Tank 1 after destroying Tank 2");
        assertEquals(0, projectileSizeAfterSecondHit, "Projectiles list should be empty after the second hit");
    }
}