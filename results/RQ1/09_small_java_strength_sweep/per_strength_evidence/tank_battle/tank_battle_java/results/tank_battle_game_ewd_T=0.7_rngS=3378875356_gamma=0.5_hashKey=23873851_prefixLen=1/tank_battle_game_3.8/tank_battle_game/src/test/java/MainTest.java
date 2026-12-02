import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();

        // Verify the default state of the Arena.
        assertEquals(-1, arena.getWinnerId(), "Winner Id should be -1 after initialization.");
        
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks in the default fixture.");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Rotate Tank 1 from EAST to SOUTH using A06.
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should be blocked by the obstacle at (1,2) using A07.
        arena.moveForward(1);

        // Verify the position of Tank 1 is unchanged using A11, A17, and A18.
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should remain 1 after attempted movement into obstacle.");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should remain 1 after attempted movement into obstacle.");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture and reset it.
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Make the first shot by Tank 1 to Tank 2 using A08.
        arena.fire(1);
        // Advance the tick three times using A09 to move the projectile.
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the state after the first hit.
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after the first hit.");
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the first hit.");

        // Make the second shot by Tank 1 to Tank 2 using A08.
        arena.fire(1);
        // Advance the tick three times using A09 to move the projectile.
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the final state after the second hit.
        tank2 = arena.getTank(2);
        tank2 = arena.getTank(2);
        int winnerId = arena.getWinnerId();
        projectiles = arena.getProjectiles();
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after the second hit.");
        assertEquals(1, winnerId, "Winner Id should be 1 after destroying Tank 2.");
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after the final state.");
    }
}