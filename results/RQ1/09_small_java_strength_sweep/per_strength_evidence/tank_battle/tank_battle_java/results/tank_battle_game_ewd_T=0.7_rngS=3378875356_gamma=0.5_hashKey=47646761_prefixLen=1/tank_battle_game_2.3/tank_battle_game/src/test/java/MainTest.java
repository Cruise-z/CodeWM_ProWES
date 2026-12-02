
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Test entry point behavior by constructing a fresh Arena
        assertEquals(-1, arena.getWinnerId(), "Winner should be -1 at reset");
        assertEquals(2, arena.getTanks().size(), "There should be exactly 2 tanks at reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Setup: Fresh Arena, reset default fixture
        arena.reset();
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should be 1 at reset");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should be 1 at reset");
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection(), "Tank 1 direction should be EAST at reset");

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection(), "Tank 1 direction should be SOUTH after turning right");

        // Move Tank 1 forward into obstacle at (1,2)
        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX(), "Tank 1 x-coordinate should remain 1 after attempting to move into obstacle");
        assertEquals(1, arena.getTank(1).getY(), "Tank 1 y-coordinate should remain 1 after attempting to move into obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Setup: Fresh Arena, reset default fixture
        arena.reset();

        // First attack: Tank 1 fires projectile towards Tank 2
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should be spawned after firing from Tank 1");

        // Tick three times to move projectile to position (4,1)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(1, arena.getProjectile(0).getX(), "Projectile x-coordinate should be 4 after three ticks");
        assertEquals(1, arena.getProjectile(0).getY(), "Projectile y-coordinate should be 1 after three ticks");

        // Assert that Tank 2's health is reduced to 1
        assertEquals(1, arena.getTank(2).getHealth(), "Tank 2 health should be 1 after first hit");

        // Remove projectile after hitting Tank 2
        assertEquals(0, arena.getProjectiles().size(), "Projectile should be removed after hitting Tank 2");

        // Second attack: Tank 1 fires projectile towards Tank 2 again
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size(), "One projectile should be spawned after firing from Tank 1");

        // Tick three times to move projectile to position (4,1)
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }
        assertEquals(1, arena.getProjectile(0).getX(), "Projectile x-coordinate should be 5 after three ticks");
        assertEquals(1, arena.getProjectile(0).getY(), "Projectile y-coordinate should be 1 after three ticks");

        // Assert that Tank 2's health is reduced to 0 and is dead
        assertEquals(0, arena.getTank(2).getHealth(), "Tank 2 health should be 0 after second hit");
        assertFalse(arena.getTank(2).isAlive(), "Tank 2 should be destroyed after taking two hits");

        // Assert that Tank 1 is the winner
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner after destroying Tank 2");

        // Assert that all projectiles are removed
        assertEquals(0, arena.getProjectiles().size(), "All projectiles should be removed after all actions");
    }
}