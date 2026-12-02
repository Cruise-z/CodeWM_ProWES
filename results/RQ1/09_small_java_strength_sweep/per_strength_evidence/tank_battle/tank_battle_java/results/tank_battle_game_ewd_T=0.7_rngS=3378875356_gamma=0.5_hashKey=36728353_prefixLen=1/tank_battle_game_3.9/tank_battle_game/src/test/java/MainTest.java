import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Main.Arena();
        arena.reset(); // Ensure a fresh state before each test
    }

    @Test
    void testMainEntry() {
        new Main.Main();
        arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "Should be 2 tanks initially");
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 1), "Should have Tank 1");
        assertTrue(tanks.stream().anyMatch(t -> t.getId() == 2), "Should have Tank 2");
    }

    @Test
    void testMovementObstacleBlocking() {
        arena.turnRight(1); // Turn Tank 1 to face SOUTH
        arena.moveForward(1); // Move Tank 1 forward, towards obstacle at (1,2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 should remain at x=1 after blocked movement");
        assertEquals(1, tank1.getY(), "Tank 1 should remain at y=1 after blocked movement");
    }

    @Test
    void testProjectileHitAndWinner() {
        arena.fire(1); // Fire from Tank 1
        arena.tick(); // Advance projectiles; projectile hits obstacle at (2,1), no effect
        arena.tick(); // Advance projectiles; projectile hits obstacle at (3,1), no effect
        arena.tick(); // Advance projectiles; projectile hits obstacle at (4,1), no effect

        arena.fire(1); // Fire again from Tank 1
        arena.tick(); // Advance projectiles; projectile hits obstacle at (2,1), no effect
        arena.tick(); // Advance projectiles; projectile hits obstacle at (3,1), no effect
        arena.tick(); // Advance projectiles; projectile hits obstacle at (4,1), no effect

        arena.tick(); // Advance projectiles; projectile hits Tank 2 at (5,1), deals 1 damage, health becomes 1
        arena.tick(); // Advance projectiles; projectile hits obstacle at (5,1), no effect

        arena.tick(); // Advance projectiles; projectile hits Tank 2 again, deals 1 more damage, health becomes 0
        arena.tick(); // Advance projectiles; projectile hits obstacle at (5,1), no effect

        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertTrue(projectiles.isEmpty(), "All projectiles should be removed after collision");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be dead");
        assertTrue(arena.getTank(1).isAlive(), "Tank 1 should be alive");

        assertEquals(2, arena.getTank(2).getHealth(), "Initial health of Tank 2 should be 2");
        arena.tick(); // Advance projectiles; no effect as all tanks are dead

        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1 after destroying Tank 2");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should remain dead");
        assertTrue(arena.getTank(1).isAlive(), "Tank 1 should remain alive");
        assertTrue(projectiles.isEmpty(), "All projectiles should remain removed");
    }
}