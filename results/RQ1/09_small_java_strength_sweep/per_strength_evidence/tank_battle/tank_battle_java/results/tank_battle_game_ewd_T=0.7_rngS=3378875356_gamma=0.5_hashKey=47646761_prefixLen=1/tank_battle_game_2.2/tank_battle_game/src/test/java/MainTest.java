
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at the start");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be two tanks at the start");
        assertEquals(1, tanks.get(0).getId(), "First tank should have id 1");
        assertEquals(2, tanks.get(1).getId(), "Second tank should have id 2");
        assertTrue(tanks.get(0).isAlive(), "Both tanks should be alive");
        assertTrue(tanks.get(1).isAlive(), "Both tanks should be alive");
        assertEquals(2, tanks.get(0).getHealth(), "Both tanks should have health 2");
        assertEquals(2, tanks.get(1).getHealth(), "Both tanks should have health 2");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles at the start");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Test movement blocking by obstacle
        arena.turnRight(1);  // Tank 1 turns to face SOUTH
        arena.moveForward(1);  // Tank 1 attempts to move into obstacle at (1,2)

        assertEquals(1, arena.getTank(1).getX(), "Tank 1's x-coordinate should remain 1");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1's y-coordinate should remain 1");

        arena.turnRight(1);  // Tank 1 turns to face WEST
        arena.moveForward(1);  // Tank 1 moves to (0,1)
        assertEquals(0, arena.getTank(1).getX(), "Tank 1's x-coordinate should be 0");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1's y-coordinate should be 1");

        arena.moveForward(1);  // Tank 1 attempts to move into obstacle at (0,5)
        assertEquals(0, arena.getTank(1).getX(), "Tank 1's x-coordinate should remain 0");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1's y-coordinate should remain 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Test projectile travel and damage leading to winner
        arena.fire(1);  // Tank 1 fires a projectile towards Tank 2
        arena.tick();  // Advance projectile to (2,1)
        arena.tick();  // Advance projectile to (3,1)
        arena.tick();  // Advance projectile to (4,1)

        assertEquals(2, arena.getTank(2).getHealth(), "Tank 2's health should be 2");

        arena.tick();  // Advance projectile to (5,1), hit Tank 2
        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2's health should be 1");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles after hitting Tank 2");

        arena.fire(1);  // Tank 1 fires another projectile towards Tank 2
        arena.tick();  // Advance projectile to (2,1)
        arena.tick();  // Advance projectile to (3,1)
        arena.tick();  // Advance projectile to (4,1)
        arena.tick();  // Advance projectile to (5,1), hit Tank 2 again

        assertEquals(0, arena.getTank(2).getHealth(), "Tank 2's health should be 0");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed");
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles after second hit");
    }
}