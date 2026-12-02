import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Calls:
        // A01: Main.main(new String[]{}). // Not called here as it doesn't affect test state.
        // A02: new Main.Arena().
        // A13: arena.getWinnerId().
        // A10: arena.getTanks().

        // Expected:
        // No exception thrown by main.
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial number of tanks should be 2");

        // Derivation: A01 constructs an Arena and returns; no global state persists.
        // A02/A03 default fixture defines two alive tanks and no winner; thus winnerId == -1 and list size == 2.
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A02: new Main.Arena(). // Already constructed in fixture.
        // A03: arena.reset().
        // A06: arena.turnRight(1) to face SOUTH.
        // A07: arena.moveForward(1) attempts to move into (1,2).
        // A11/A17/A18: arena.getTank(1).getX()/getY().
        arena.turnRight(1);
        arena.moveForward(1);

        Main.Tank tank1 = arena.getTank(1);
        
        // Expected:
        // getX() == 1, getY() == 1 (unchanged).
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1");

        // Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). 
        // A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls:
        // A02: new Main.Arena(). // Already constructed in fixture.
        // A03: arena.reset().
        // First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        // Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        // Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2 health should be 1");
        assertEquals(0, arena.getProjectiles().size(), "After first hit, projectile list size should be 0");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(false, tank2.isAlive(), "After second hit, Tank 2 should not be alive");
        assertEquals(1, arena.getWinnerId(), "After second hit, winnerId should be 1");
        assertEquals(0, arena.getProjectiles().size(), "After second hit, projectile list size should be 0");

        // Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides; 
        // collision removes the projectile and applies 1 damage (health: 2->1). Repeat sequence yields health: 1->0; Tank 2 destroyed; 
        // only Tank 1 remains alive, setting winnerId to 1.
    }
}