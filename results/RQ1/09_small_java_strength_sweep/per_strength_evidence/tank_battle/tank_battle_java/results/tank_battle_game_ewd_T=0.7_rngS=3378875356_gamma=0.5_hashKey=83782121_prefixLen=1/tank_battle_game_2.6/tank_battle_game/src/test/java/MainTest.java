import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02
        Main.Arena arena = new Main.Arena();
        
        // Call getWinnerId via A13
        int winnerId = arena.getWinnerId();
        
        // Call getTanks via A10
        List<Main.Tank> tanks = arena.getTanks();

        // No exception thrown by main
        assertNotNull(arena);

        // getWinnerId() returns -1
        assertEquals(-1, winnerId);

        // getTanks().size() returns 2
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Fresh Arena with reset default fixture via A02 and A03
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        
        // Turn Tank 1 right from EAST to SOUTH via A06
        arena.turnRight(1);

        // Move Tank 1 forward attempting to enter obstacle at (1,2) via A07
        arena.moveForward(1);

        // Get Tank 1's position via A11/A17/A18
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // getX() == 1, getY() == 1 (unchanged)
        assertEquals(1, x);
        assertEquals(1, y);
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture via A02 and A03
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        
        // First attack: Fire from Tank 1 and then tick three times via A08 and A09
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: Health of Tank 2 and size of projectiles list via A11/A20 and A12
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectilesAfterFirstHit = arena.getProjectiles();

        // After first hit: Tank 2 health == 1; projectiles list is empty
        assertEquals(1, healthAfterFirstHit);
        assertTrue(projectilesAfterFirstHit.isEmpty());

        // Second attack: Fire from Tank 1 and then tick three times via A08 and A09
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: Alive status of Tank 2, winnerId, and size of projectiles list via A11/A21, A13 and A12
        boolean isTank2AliveAfterSecondHit = tank2.isAlive();
        int winnerIdAfterSecondHit = arena.getWinnerId();
        List<Main.Projectile> projectilesAfterSecondHit = arena.getProjectiles();

        // After second hit: Tank 2 isAlive == false; winnerId == 1; projectiles list is empty
        assertFalse(isTank2AliveAfterSecondHit);
        assertEquals(1, winnerIdAfterSecondHit);
        assertTrue(projectilesAfterSecondHit.isEmpty());
    }
}