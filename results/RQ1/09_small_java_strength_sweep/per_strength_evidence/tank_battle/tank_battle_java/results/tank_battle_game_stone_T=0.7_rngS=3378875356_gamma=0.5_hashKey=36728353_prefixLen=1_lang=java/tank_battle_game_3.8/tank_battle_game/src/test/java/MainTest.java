import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state for each test
    }

    @Test
    public void testMainEntry() {
        new Main.Main(); // Simulate calling the main method
        assertEquals(-1, arena.getWinnerId(), "Winner ID should be -1 at start");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should have two tanks initially");
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 1 && t.getHealth() == 2), "Tank 1 should be alive with health 2");
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 2 && t.getHealth() == 2), "Tank 2 should be alive with health 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 forward, expect it to stay at (1,1) due to obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at X=1 after attempting to move forward into obstacle");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at Y=1 after attempting to move forward into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        arena.fire(1); // Tank 1 fires a projectile at Tank 2
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hits Tank 2
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have health 1 after being hit once");
        assertFalse(arena.getProjectiles().isEmpty(), "Should still have projectiles in play");
        
        arena.fire(1); // Tank 1 fires a second projectile at Tank 2
        arena.tick(); // Move projectile to (2,1)
        arena.tick(); // Move projectile to (3,1)
        arena.tick(); // Move projectile to (4,1)
        arena.tick(); // Move projectile to (5,1), hits Tank 2 again
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive(), "Tank 2 should be dead after being hit twice");
        assertTrue(arena.getProjectiles().isEmpty(), "All projectiles should be removed after collision");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
    }
}