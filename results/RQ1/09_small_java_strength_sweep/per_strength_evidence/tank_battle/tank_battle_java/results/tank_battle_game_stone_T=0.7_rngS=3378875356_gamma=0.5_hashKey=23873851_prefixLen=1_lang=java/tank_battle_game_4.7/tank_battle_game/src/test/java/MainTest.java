import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Construct the Arena through Main
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Assertions for default state
        assertEquals(-1, arena.getWinnerId(), "Winner Id should be -1 after initialization");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks in the arena");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture
        arena.reset();

        // Attempt to move Tank 1 into an obstacle
        arena.turnRight(1);
        arena.moveForward(1);

        // Verify Tank 1 hasn't moved
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x = 1");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y = 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();

        // Reset to default fixture
        arena.reset();

        // Tank 1 fires at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken damage
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 health left after being hit once");

        // Tank 1 fires again at Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has been destroyed and Tank 1 is declared the winner
        assertFalse(tank2.isAlive(), "Tank 2 should be dead");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "There should be no remaining projectiles after collision and removal");
        assertEquals(1, arena.getWinnerId(), "Winner Id should be 1 after defeating Tank 2");
    }
}