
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
        // Fixture: Fresh Arena with default fixture.
        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Call methods to turn Tank 1 right to face SOUTH and attempt to move into obstacle
        arena.turnRight(1);
        arena.moveForward(1);

        // Expected: Tank 1 position unchanged (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture.
        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Call methods for the first attack by Tank 1
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe state after first hit: Tank 2 health should be 1, no projectiles remaining
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Call methods for the second attack by Tank 1
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Observe state after second hit: Tank 2 should be destroyed, Tank 1 wins, no projectiles remaining
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}