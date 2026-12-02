import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {
  
    @Test
    void testMainEntry() {
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1); // Tank 1 now faces SOUTH instead of EAST
        arena.moveForward(1);
        
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        
        // First shot hits Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(2, arena.getProjectiles().size()); // One projectile is fired but not yet moved
        
        // Second shot hits and destroys Tank 2
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        assertEquals(false, tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size()); // All projectiles should be removed
    }
}