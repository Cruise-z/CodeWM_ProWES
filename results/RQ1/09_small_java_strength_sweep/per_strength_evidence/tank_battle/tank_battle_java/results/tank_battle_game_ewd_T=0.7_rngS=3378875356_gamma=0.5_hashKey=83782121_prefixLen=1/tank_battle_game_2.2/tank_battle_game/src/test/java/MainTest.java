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
        Main.Tank tank1 = arena.getTank(1);
        
        assertNotNull(tank1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());

        // turnRight Tank 1 to face SOUTH via A06
        arena.turnRight(1);

        // moveForward Tank 1 attempts to move into (1,2) via A07
        arena.moveForward(1);

        // getX() == 1, getY() == 1 (unchanged) via A11/A17/A18
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Fresh Arena with default fixture via A02 and A03
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertNotNull(tank1);
        assertNotNull(tank2);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(2, tank1.getHealth());
        assertEquals(2, tank2.getHealth());

        // First attack: fire from Tank 1 to (2,1) then tick three times via A08 and A09
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: tank2 health == 1; projectiles size == 0 via A11/A20/A12
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Second attack: fire from Tank 1 to (5,1) then tick three times via A08 and A09
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Observe: tank2 isAlive == false; getWinnerId() == 1; projectiles size == 0 via A11/A21/A13/A12
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}