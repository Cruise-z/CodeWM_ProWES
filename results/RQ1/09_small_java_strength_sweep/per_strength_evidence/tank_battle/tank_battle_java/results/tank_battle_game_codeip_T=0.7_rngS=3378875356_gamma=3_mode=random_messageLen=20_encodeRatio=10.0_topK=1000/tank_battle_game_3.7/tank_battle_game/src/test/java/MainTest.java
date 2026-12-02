
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntry() {
        // Fixture: None; tests entrypoint behavior.
        // Call Main.main and create a fresh Arena.
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Expected: No exception thrown by main; winnerId == -1 and exactly 2 tanks
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with default reset state.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 starts at (1,1) facing EAST; turn right to face SOUTH, then move forward.
        arena.turnRight(1);
        arena.moveForward(1);

        // Expected: Tank 1 position should remain at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default reset state.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 fires at Tank 2; tick 3 times.
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Expected: After first hit, Tank 2 health should be 1; no projectiles remaining
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Tank 1 fires again, tank 2 health goes to 0; tick 3 times.
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Expected: After second hit, Tank 2 should not be alive; winner should be Tank 1; no projectiles remaining
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}