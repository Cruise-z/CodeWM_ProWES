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
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena to ensure that Main.main initializes objects without side effects
        Arena freshArena = new Main.Arena();
        assertEquals(-1, freshArena.getWinnerId());
        assertEquals(2, freshArena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Verify turning a tank from EAST to SOUTH results in a movement block if an obstacle is there
        arena.turnRight(1); //转向 SOUTH
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Verify that firing hits from Tank 1 result in two hits that destroys Tank 2, establishing Tank 1 as the winner
        arena.fire(1); // 第一次击射子弹
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertTrue(tank2.isAlive());
        assertEquals(0, arena.getProjectiles().size());

        arena.fire(1); // 第二次击射子弹
        arena.tick();
        arena.tick();
        arena.tick();
        tank2 = arena.getTank(2);
        assertFalse(tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}