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
        this.arena = new Main.Arena();
        this.arena.reset();
    }

    @Test
    public void testMainEntry() {
        assertEquals(-1, arena.getWinnerId());

        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        int tankId = 1;
        int expectedX = 1;
        int expectedY = 1;

        // Rotate Tank 1 (Facing EAST) to SOUTH
        arena.turnRight(tankId);

        // Attempt move into (1,2) where there's an obstacle
        arena.moveForward(tankId);

        assertEquals(expectedX, arena.getTank(tankId).getX());
        assertEquals(expectedY, arena.getTank(tankId).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        int attackerTankId = 1;
        int targetTankId = 2;

        // First hit from attackerTankId
        arena.fire(attackerTankId);

        // Advance projectile to target
        arena.tick();
        arena.tick();
        arena.tick();

        assertEquals(1, arena.getTank(targetTankId).getHealth());
        assertEquals(1, arena.getProjectiles().size());

        // Second hit from attackerTankId
        arena.fire(attackerTankId);

        // Advance projectile to target again
        arena.tick();
        arena.tick();
        arena.tick();

        assertFalse(arena.getTank(targetTankId).isAlive());
        assertEquals(attackerTankId, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}