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
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection());
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());

        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());

        arena.moveForward(1);
        assertEquals(Main.Direction.SOUTH, arena.getTank(1).getDirection());
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection());
        assertEquals(Main.Direction.WEST, arena.getTank(2).getDirection());
        assertEquals(2, arena.getTank(1).getHealth());
        assertEquals(2, arena.getTank(2).getHealth());
        assertFalse(arena.getTank(1).isAlive());
        assertFalse(arena.getTank(2).isAlive());
        assertEquals(-1, arena.getWinnerId());

        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(2, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(2, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(1).getDirection());
        assertEquals(3, arena.getProjectiles().get(1).getX());
        assertEquals(1, arena.getProjectiles().get(1).getY());

        arena.tick();
        assertEquals(2, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(1).getDirection());
        assertEquals(4, arena.getProjectiles().get(1).getX());
        assertEquals(1, arena.getProjectiles().get(1).getY());

        arena.tick();
        assertEquals(2, arena.getTank(2).getHealth());
        assertEquals(-1, arena.getWinnerId());

        assertTrue(arena.getProjectiles().isEmpty());
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection());
        assertEquals(Main.Direction.WEST, arena.getTank(2).getDirection());
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        assertEquals(5, arena.getTank(2).getX());
        assertEquals(1, arena.getTank(2).getY());

        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(2, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(3, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(4, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(1, arena.getTank(2).getHealth());
        assertEquals(-1, arena.getWinnerId());

        assertTrue(arena.getProjectiles().isEmpty());
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection());
        assertEquals(Main.Direction.WEST, arena.getTank(2).getDirection());
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        assertEquals(5, arena.getTank(2).getX());
        assertEquals(1, arena.getTank(2).getY());

        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(2, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(3, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());
        assertEquals(4, arena.getProjectiles().get(0).getX());
        assertEquals(1, arena.getProjectiles().get(0).getY());

        arena.tick();
        assertEquals(0, arena.getTank(2).getHealth());
        assertEquals(-1, arena.getWinnerId());

        assertTrue(arena.getProjectiles().isEmpty());
        assertEquals(Main.Direction.EAST, arena.getTank(1).getDirection());
        assertEquals(Main.Direction.WEST, arena.getTank(2).getDirection());
        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
        assertEquals(5, arena.getTank(2).getX());
        assertEquals(1, arena.getTank(2).getY());

        assertFalse(arena.getTank(2).isAlive());
        assertTrue(arena.getTank(1).isAlive());
        assertEquals(1, arena.getWinnerId());

        assertTrue(arena.getProjectiles().isEmpty());
    }
}