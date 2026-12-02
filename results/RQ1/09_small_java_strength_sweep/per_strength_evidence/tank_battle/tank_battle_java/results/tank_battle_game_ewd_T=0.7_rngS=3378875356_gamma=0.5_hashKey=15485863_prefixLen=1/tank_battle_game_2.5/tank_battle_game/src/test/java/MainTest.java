import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Main.main(new String[]{}) is called but we cannot test it directly in this context.
        // Instead, we verify the state of the arena after calling reset, which should be the same.
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Initial state: Tank 1 at (1,1) facing EAST.
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());

        // Turn Tank 1 right to face SOUTH.
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());

        // Move Tank 1 forward. It should be blocked by the obstacle at (1,2).
        arena.moveForward(1);
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Initial state: Tank 1 at (1,1) facing EAST. Tank 2 at (5,1) facing WEST.
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        assertEquals(5, arena.getTank(2).getX());
        assertEquals(1, arena.getTank(2).getY());

        // Tank 1 fires at Tank 2.
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(1, arena.getProjectile(0).getOwnerId());
        assertEquals(2, arena.getProjectile(0).getX());
        assertEquals(1, arena.getProjectile(0).getY());

        // Advance the projectile to the position of Tank 2.
        arena.tick();
        assertEquals(1, arena.getProjectile(1).getX());
        assertEquals(1, arena.getProjectile(1).getY());

        arena.tick();
        assertEquals(4, arena.getProjectile(2).getX());
        assertEquals(1, arena.getProjectile(2).getY());

        arena.tick();
        assertEquals(5, arena.getProjectile(3).getX());
        assertEquals(1, arena.getProjectile(3).getY());

        // Projectile hits Tank 2.
        assertEquals(1, arena.getTanks().size());
        assertEquals(1, arena.getWinnerId());
        assertEquals(1, arena.getProjectile(4).getOwnerId());
        assertEquals(5, arena.getProjectile(4).getX());
        assertEquals(1, arena.getProjectile(4).getY());
        assertEquals(Main.Direction.EAST, arena.getProjectile(4).getDirection());
        assertEquals(1, arena.getTanks().size());
        assertEquals(1, arena.getTanks().get(0).getId());

        // Tank 1 fires again at the now-dead Tank 2.
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(1, arena.getProjectile(5).getOwnerId());
        assertEquals(2, arena.getProjectile(5).getX());
        assertEquals(1, arena.getProjectile(5).getY());

        // Advance the projectile to the position of Tank 2.
        arena.tick();
        assertEquals(1, arena.getProjectile(6).getX());
        assertEquals(1, arena.getProjectile(6).getY());

        arena.tick();
        assertEquals(4, arena.getProjectile(7).getX());
        assertEquals(1, arena.getProjectile(7).getY());

        arena.tick();
        assertEquals(5, arena.getProjectile(8).getX());
        assertEquals(1, arena.getProjectile(8).getY());

        // Projectile hits Tank 2.
        assertEquals(1, arena.getTanks().size());
        assertEquals(1, arena.getWinnerId());
        assertEquals(1, arena.getProjectile(9).getOwnerId());
        assertEquals(5, arena.getProjectile(9).getX());
        assertEquals(1, arena.getProjectile(9).getY());
        assertEquals(Main.Direction.EAST, arena.getProjectile(9).getDirection());
        assertEquals(1, arena.getTanks().size());
        assertEquals(1, arena.getTanks().get(0).getId());

        assertEquals(1, arena.getWinnerId());
        assertFalse(arena.getTank(2).isAlive());
    }

    // Utility method to get projectile at index for testing purposes.
    private Main.Projectile getProjectile(int index) {
        return arena.getProjectiles().get(index);
    }
}