import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntry() {
        // Call Main.main and ensure it returns without side effects
        Main.main(new String[]{});
        
        // Construct a fresh Arena and observe default deterministic state
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Construct a fresh Arena with reset default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2)
        // Turn Tank 1 from EAST to SOUTH
        arena.turnRight(1);

        // Move Tank 1 forward, attempting to move into (1,2) obstacle
        arena.moveForward(1);

        // Verify Tank 1 position remains unchanged at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 x-coordinate should be 1");
        assertEquals(1, tank1.getY(), "Tank 1 y-coordinate should be 1");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Construct a fresh Arena with default fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2
        // First attack: Tank 1 fires a projectile
        arena.fire(1);
        // Advance the projectile three ticks to hit Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 health is reduced to 1 and no projectiles remain
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be 1 after first hit");
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "No projectiles should remain after first hit");

        // Second attack: Tank 1 fires another projectile
        arena.fire(1);
        // Advance the projectile three ticks to destroy Tank 2
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 is destroyed, Tank 1 is the winner, and no projectiles remain
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");
        assertEquals(1, arena.getWinnerId(), "Winner should be Tank 1");
        assertEquals(0, arena.getProjectiles().size(), "No projectiles should remain after second hit");
    }
}