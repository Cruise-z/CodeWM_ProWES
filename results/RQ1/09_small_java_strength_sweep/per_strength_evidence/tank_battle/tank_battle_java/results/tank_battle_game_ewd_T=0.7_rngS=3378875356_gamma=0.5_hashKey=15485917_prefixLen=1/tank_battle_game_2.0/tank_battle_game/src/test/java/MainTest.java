import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Calls
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected
        assertEquals(-1, winnerId, "Default winner id should be -1");
        assertEquals(2, tanks.size(), "Default fixture should have 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup fixture: Fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Actions: Turn Tank 1 right to face SOUTH, then move forward into obstacle
        arena.turnRight(1);
        arena.moveForward(1);

        // Get Tank 1's position
        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Tank 1 should be found");
        int x = tank.getX();
        int y = tank.getY();

        // Expected: Position should be unchanged
        assertEquals(1, x, "Tank 1's x-coordinate should be 1");
        assertEquals(1, y, "Tank 1's y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup fixture: Fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Fire from Tank 1, then tick three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: Health of Tank 2, number of projectiles
        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Tank 2 should be found");
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstTick = arena.getProjectiles();

        // Expected: Health of Tank 2 is 1, no projectiles left
        assertEquals(1, healthAfterFirstHit, "Tank 2's health after first hit should be 1");
        assertTrue(projectilesAfterFirstTick.isEmpty(), "No projectiles should be left after resolving first hit");

        // Second attack: Fire from Tank 1, then tick three times
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: Alive state of Tank 2, number of projectiles, winner id
        boolean isTank2AliveAfterSecondHit = tank2.isAlive();
        List<Main.Projectile> projectilesAfterSecondTick = arena.getProjectiles();
        int winnerId = arena.getWinnerId();

        // Expected: Tank 2 is not alive, no projectiles left, winner id is 1
        assertFalse(isTank2AliveAfterSecondHit, "Tank 2 should be destroyed after second hit");
        assertTrue(projectilesAfterSecondTick.isEmpty(), "No projectiles should be left after resolving second hit");
        assertEquals(1, winnerId, "Winner id should be 1 after destroying Tank 2");
    }
}