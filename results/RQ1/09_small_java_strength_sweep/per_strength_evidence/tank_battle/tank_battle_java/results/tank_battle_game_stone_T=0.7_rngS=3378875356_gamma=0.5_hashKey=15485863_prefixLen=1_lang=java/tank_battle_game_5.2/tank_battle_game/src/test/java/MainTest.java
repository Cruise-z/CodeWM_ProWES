// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setup() {
        this.arena = new Main.Arena();
        this.arena.reset();
    }

    @Test
    public void testMainEntry() {
        assertEquals(-1, this.arena.getWinnerId());
        List<Main.Tank> tanks = this.arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        this.arena.reset();
        
        this.arena.turnRight(1); // Tank 1 turns SOUTH
        this.arena.moveForward(1); // Attempt move into (1,2) obstacle
        assertEquals(1, this.arena.getTank(1).getX());
        assertEquals(1, this.arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        this.arena.reset();

        this.arena.fire(1); // Tank 1 shoots projectile towards Tank 2
        this.arena.tick(); // Move the projectile one step
        this.arena.tick(); // Move the projectile another step
        this.arena.tick(); // Move the projectile to Tank 2

        assertEquals(1, this.arena.getTank(2).getHealth());
        assertEquals(1, this.arena.getProjectiles().size());
        
        this.arena.fire(1); // Tank 1 shoots again
        this.arena.tick(); // Move the projectile one step
        this.arena.tick(); // Move the projectile another step
        this.arena.tick(); // Move the projectile to Tank 2

        assertEquals(1, this.arena.getProjectiles().size());
        assertEquals(-1, this.arena.getWinnerId());

        this.arena.tick(); // Remove Tank 2
        assertEquals(2, this.arena.getProjectiles().size());
        
        this.arena.tick();

        assertEquals(1, this.arena.getWinnerId());
        assertEquals(2, this.arena.getProjectiles().size());
        
        this.arena.tick();

        assertEquals(1, this.arena.getWinnerId());
    }
}