import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
        assertEquals(-1, winnerId, "Initial winner id should be -1");
        assertEquals(2, tanks.size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Calls
        arena.turnRight(1); // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1); // Tank 1 attempts to move forward into obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Expected
        assertEquals(1, x, "Tank 1's x-coordinate should remain 1");
        assertEquals(1, y, "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires and projectile hits Tank 2
        arena.fire(1); // Tank 1 fires a projectile from (1,1) to (2,1)
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile moves to (4,1)
        arena.tick(); // Projectile moves to (5,1) where Tank 2 is located
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        // Expected
        assertEquals(1, healthAfterFirstHit, "Tank 2's health should be reduced to 1 after first hit");
        assertEquals(0, projectilesAfterFirstHit.size(), "Projectile should be removed after hitting Tank 2");

        // Second attack: Tank 1 fires again and projectile hits Tank 2
        arena.fire(1); // Tank 1 fires a projectile from (1,1) to (2,1)
        arena.tick(); // Projectile moves to (3,1)
        arena.tick(); // Projectile moves to (4,1)
        arena.tick(); // Projectile moves to (5,1) where Tank 2 is already destroyed
        boolean isTank2AliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // Expected
        assertFalse(isTank2AliveAfterSecondHit, "Tank 2 should be destroyed after second hit");
        assertEquals(1, winnerIdAfterSecondHit, "Winner id should be 1 as Tank 1 is the last tank standing");
        assertEquals(0, projectilesAfterSecondHit.size(), "Projectile should be removed after hitting the already destroyed Tank 2");
    }
}