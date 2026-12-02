
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntry() {
        // Fixture: None; tests entrypoint behavior.
        // Call Main.main and expect no exceptions.
        Main.main(new String[]{});
        
        // Construct a fresh Arena and observe default deterministic state (winner=-1, two tanks).
        Main.Arena arena = new Main.Arena();

        // Expected: No exception thrown by main; winnerId == -1; getTanks().size() == 2.
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture.
        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Call:
        // A06: arena.turnRight(1) to face SOUTH.
        // A07: arena.moveForward(1) attempts to move into (1,2).
        // A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Expected: getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, x);
        assertEquals(1, y);
    }

    @Test
    void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture.
        // Tank 1 at (1,1), facing EAST.
        // Tank 2 at (5,1), facing WEST.
        // Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Call:
        // A08: arena.fire(1);
        // A09: arena.tick() three times.
        // Observe: A11/A20: arena.getTank(2).getHealth().
        // A12: arena.getProjectiles().size().
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstAttack = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstAttack = arena.getProjectiles();

        // Expected: After first hit: Tank 2 health == 1; projectiles size == 0.
        assertEquals(1, healthAfterFirstAttack);
        assertEquals(0, projectilesAfterFirstAttack.size());

        // Call:
        // A08: arena.fire(1);
        // A09: arena.tick() three times.
        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId().
        // A12: arena.getProjectiles().size().
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        boolean tank2AliveAfterSecondAttack = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondAttack = arena.getProjectiles();

        // Expected: After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        assertFalse(tank2AliveAfterSecondAttack);
        assertEquals(1, winnerId);
        assertEquals(0, projectilesAfterSecondAttack.size());
    }
}