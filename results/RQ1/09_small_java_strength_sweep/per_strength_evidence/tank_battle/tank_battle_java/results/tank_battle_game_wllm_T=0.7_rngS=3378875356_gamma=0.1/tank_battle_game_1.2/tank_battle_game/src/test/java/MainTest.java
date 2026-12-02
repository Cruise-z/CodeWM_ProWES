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
        
        // 3. Expected:
        //    - No exception thrown by main.
        //    - getWinnerId() returns -1.
        //    - getTanks().size() returns 2.
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // 2. Calls:
        //    - A02: new Main.Arena().
        //    - A03: arena.reset().
        //    - A06: arena.turnRight(1) to face SOUTH.
        //    - A07: arena.moveForward(1) attempts to move into (1,2).
        //    - A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);

        // 3. Expected:
        //    - getX() == 1, getY() == 1 (unchanged).
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // 2. Calls:
        //    - A02: new Main.Arena().
        //    - A03: arena.reset().
        //    - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        //    - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}