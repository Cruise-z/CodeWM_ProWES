import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call the main method
        Main.main(new String[]{});

        // Construct a fresh Arena
        Main.Arena arena = new Main.Arena();

        // Verify winnerId is -1
        assertEquals(-1, arena.getWinnerId());

        // Verify there are exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turn Tank 1 to face SOUTH
        arena.turnRight(1);

        // Attempt to move Tank 1 forward, which should block at the obstacle
        arena.moveForward(1);

        // Verify Tank 1's position remains (1, 1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena and reset it
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires a projectile at Tank 2
        arena.fire(1);

        // Advance the projectiles three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2's health is reduced to 1
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());

        // Verify no projectiles remain
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());

        // Second attack: Tank 1 fires another projectile at Tank 2
        arena.fire(1);

        // Advance the projectiles three ticks
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Verify Tank 2 is destroyed (health == 0 and isAlive == false)
        assertFalse(tank2.isAlive());
        assertEquals(0, tank2.getHealth());

        // Verify Tank 1 is the winner
        assertEquals(1, arena.getWinnerId());

        // Verify no projectiles remain
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size());
    }
}