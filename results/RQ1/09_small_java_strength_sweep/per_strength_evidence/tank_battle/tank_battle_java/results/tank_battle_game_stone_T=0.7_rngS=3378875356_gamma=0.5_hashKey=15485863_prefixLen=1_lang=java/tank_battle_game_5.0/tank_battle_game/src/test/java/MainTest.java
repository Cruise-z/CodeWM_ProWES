import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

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
        this.arena.reset();
        
        this.arena.turnRight(1); // Tank 1 turns SOUTH
        this.arena.moveForward(1); // Attempting to move into (1,2)

        assertEquals(1, arena.getTank(1).getX());
        assertEquals(1, arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        this.arena.reset();

        this.arena.fire(1); // Tank 1 fires
        this.arena.tick();
        this.arena.tick();
        this.arena.tick();

        assertEquals(1, arena.getTank(2).getHealth());
        assertEquals(1, arena.getProjectiles().size());

        this.arena.fire(1); // Tank 1 fires again
        this.arena.tick();
        this.arena.tick();
        this.arena.tick();

        assertEquals(0, arena.getTank(2).getHealth());
        assertSame(false, arena.getTank(2).isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}