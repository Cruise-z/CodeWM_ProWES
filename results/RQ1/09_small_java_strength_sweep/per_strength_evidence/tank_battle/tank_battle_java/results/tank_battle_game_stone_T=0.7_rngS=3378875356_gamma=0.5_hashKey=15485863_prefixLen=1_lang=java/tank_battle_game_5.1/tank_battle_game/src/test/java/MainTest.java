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

        // Rotate Tank 1 to face south
        this.arena.turnRight(tankId);

        // Attempt to move Tank 1 forward (into an obstacle)
        this.arena.moveForward(tankId);

        assertEquals(expectedX, this.arena.getTank(tankId).getX());
        assertEquals(expectedY, this.arena.getTank(tankId).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        int attackerTankId = 1;
        int targetTankId = 2;

        // First hit
        this.arena.fire(attackerTankId);

        this.arena.tick();
        this.arena.tick();
        this.arena.tick();

        assertEquals(1, this.arena.getTank(targetTankId).getHealth());
        assertTrue(this.arena.getTanks().size() == 2);
        assertTrue(this.arena.getProjectiles().isEmpty());

        // Second hit
        this.arena.fire(attackerTankId);

        this.arena.tick();
        this.arena.tick();
        this.arena.tick();

        assertFalse(this.arena.getTank(targetTankId).isAlive());
        assertEquals(attackerTankId, this.arena.getWinnerId());
        assertTrue(this.arena.getProjectiles().isEmpty());
    }
}