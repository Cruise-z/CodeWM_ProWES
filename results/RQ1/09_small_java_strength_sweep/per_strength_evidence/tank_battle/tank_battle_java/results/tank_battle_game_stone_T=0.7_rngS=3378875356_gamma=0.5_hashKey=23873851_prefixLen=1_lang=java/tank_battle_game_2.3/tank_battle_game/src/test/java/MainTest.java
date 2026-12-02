import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02.
        Main.Arena arena = new Main.Arena();
        
        // Validate default deterministic state (winnerId == -1, two tanks).
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks initially");

        // Check tank positions and directions.
        Main.Tank tank1 = tanks.get(0);
        Main.Tank tank2 = tanks.get(1);
        assertEquals(1, tank1.getId(), "First tank should have id 1");
        assertEquals(1, tank1.getX(), "First tank should be at x=1");
        assertEquals(1, tank1.getY(), "First tank should be at y=1");
        assertEquals(Main.Direction.EAST, tank1.getDirection(), "First tank should be facing EAST");

        assertEquals(2, tank2.getId(), "Second tank should have id 2");
        assertEquals(5, tank2.getX(), "Second tank should be at x=5");
        assertEquals(1, tank2.getY(), "Second tank should be at y=1");
        assertEquals(Main.Direction.WEST, tank2.getDirection(), "Second tank should be facing WEST");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure initial state.
        arena.reset();

        // Tank 1 is at (1,1) facing EAST, turn right to face SOUTH.
        arena.turnRight(1);
        arena.moveForward(1);

        // Verify Tank 1 is at the same position (1,1) after attempting to move into obstacle at (1,2).
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure initial state.
        arena.reset();

        // Tank 1 fires a projectile towards Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken 1 damage and the projectile is removed.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have health 1 after being hit once");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after collision");

        // Tank 1 fires another projectile towards Tank 2.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has been destroyed and Tank 1 is the winner.
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "There should be no remaining projectiles after collision");
    }
}