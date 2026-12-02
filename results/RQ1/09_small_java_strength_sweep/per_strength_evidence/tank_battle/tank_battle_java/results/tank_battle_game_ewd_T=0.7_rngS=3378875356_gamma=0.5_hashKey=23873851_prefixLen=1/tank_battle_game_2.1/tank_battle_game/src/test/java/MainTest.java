import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Test method: testMainEntry
        // 1. Fixture: None; tests entrypoint behavior. Then constructs a fresh Arena via A02.
        // 2. Calls:
        //    - A01: Main.main(new String[]{}).
        //    - A02: new Main.Arena().
        //    - A13: arena.getWinnerId().
        //    - A10: arena.getTanks().
        // 3. Expected:
        //    - No exception thrown by main.
        //    - getWinnerId() returns -1.
        //    - getTanks().size() returns 2.
        // 4. Derivation: A01 constructs an Arena and returns; no global state persists.
        //               A02/A03 default fixture defines two alive tanks and no winner;
        //               thus winnerId == -1 and list size == 2.
        
        Main.main(new String[]{}); // A01
        
        Main.Arena arena = new Main.Arena(); // A02
        assertEquals(-1, arena.getWinnerId()); // A13
        List<Main.Tank> tanks = arena.getTanks(); // A10
        assertEquals(2, tanks.size());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Test method: testMovementObstacleBlocking
        // 1. Fixture: Fresh Arena with reset default fixture. Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        // 2. Calls:
        //    - A02: new Main.Arena().
        //    - A03: arena.reset().
        //    - A06: arena.turnRight(1) to face SOUTH.
        //    - A07: arena.moveForward(1) attempts to move into (1,2).
        //    - A11/A17/A18: arena.getTank(1).getX()/getY().
        // 3. Expected:
        //    - getX() == 1, getY() == 1 (unchanged).
        // 4. Derivation: The forward cell for Tank 1 after turning SOUTH is (1,2). A14 reports an obstacle at (1,2); A07 blocks movement into obstacles; thus coordinates remain (1,1).

        Main.Arena arena = new Main.Arena(); // A02
        arena.reset(); // A03
        arena.turnRight(1); // A06
        arena.moveForward(1); // A07

        Main.Tank tank1 = arena.getTank(1); // A11
        assertEquals(1, tank1.getX()); // A17
        assertEquals(1, tank1.getY()); // A18
    }

    @Test
    void testProjectileHitAndWinner() {
        // Test method: testProjectileHitAndWinner
        // 1. Fixture: Fresh Arena with default fixture. Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        // 2. Calls:
        //    - A02: new Main.Arena().
        //    - A03: arena.reset().
        //    - First attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A20: arena.getTank(2).getHealth(). A12: arena.getProjectiles().size().
        //    - Second attack: A08: arena.fire(1); then A09: arena.tick() three times.
        //    - Observe: A11/A21: arena.getTank(2).isAlive(); A13: arena.getWinnerId(). A12: arena.getProjectiles().size().
        // 3. Expected:
        //    - After first hit: Tank 2 health == 1; projectiles size == 0.
        //    - After second hit: Tank 2 isAlive == false; getWinnerId() == 1; projectiles size == 0.
        // 4. Derivation: A08 spawns a projectile at (2,1). Each A09 advances it: (3,1), then (4,1), then (5,1) where Tank 2 resides;
        //               collision removes the projectile and applies 1 damage (health: 2->1). Repeat sequence yields health: 1->0;
        //               Tank 2 destroyed; only Tank 1 remains alive, setting winnerId to 1.

        Main.Arena arena = new Main.Arena(); // A02
        arena.reset(); // A03

        // First attack
        arena.fire(1); // A08
        arena.tick(); // A09
        arena.tick();
        arena.tick();

        Main.Tank tank2 = arena.getTank(2); // A11
        assertEquals(1, tank2.getHealth()); // A20
        List<Main.Projectile> projectiles = arena.getProjectiles(); // A12
        assertEquals(0, projectiles.size());

        // Second attack
        arena.fire(1); // A08
        arena.tick(); // A09
        arena.tick();
        arena.tick();

        assertFalse(tank2.isAlive()); // A21
        assertEquals(1, arena.getWinnerId()); // A13
        assertEquals(0, projectiles.size()); // A12
    }
}