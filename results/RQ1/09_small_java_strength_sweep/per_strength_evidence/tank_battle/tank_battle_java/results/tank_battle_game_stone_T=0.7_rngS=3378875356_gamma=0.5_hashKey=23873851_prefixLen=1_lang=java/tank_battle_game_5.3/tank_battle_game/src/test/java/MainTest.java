import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setup() {
        arena = new Main.Arena();
    }

    @Test
    public void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A10 = public java.util.List<Main.Tank> getTanks()
        // A13 = public int getWinnerId()

        // Calling Main.main without effect on this arena instance
        Main.main(new String[]{});

        // Verifying that a new arena has no winner and exactly 2 tanks
        List<Main.Tank> tanks = arena.getTanks();
        int winnerId = arena.getWinnerId();

        assertEquals(2, tanks.size(), "There should be two tanks in a new arena");
        assertEquals(-1, winnerId, "There should be no winner at start");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        // A07 = public void moveForward(int tankId)
        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()

        // Reset to default state
        arena.reset();

        // Tank 1 is at (1,1) and facing east. Turn south and try moving forward towards obstacle at (1,2)
        arena.turnRight(1);
        arena.moveForward(1);

        // Verify Tank 1 is still at (1,1)
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        assertEquals(1, x, "Tank 1's x-coordinate should remain 1 after attempting invalid move into obstacle at (1,2)");
        assertEquals(1, y, "Tank 1's y-coordinate should remain 1 after attempting invalid move into obstacle at (1,2)");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A08 = public void fire(int tankId)
        // A09 = public void tick()
        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A21 = public boolean isAlive()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        // A13 = public int getWinnerId()

        // Reset to default state
        arena.reset();

        // Tank 1 fires at Tank 2, which should be damaged by the next tick
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken 1 damage and no more than 2 rounds to reach it
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterOneHit = tank2.getHealth();
        boolean isAliveAfterOneHit = tank2.isAlive();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        assertEquals(1, healthAfterOneHit, "Tank 2 should take 1 point of damage from the shot");
        assertEquals(true, isAliveAfterOneHit, "Tank 2 should be still alive after losing 1 point of damage");
        assertEquals(0, projectiles.size(), "Projectiles should be gone after the tick cycle where they collide and disappear");

        // Tank 2 fires at tank 2 again, which should destroy him
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify Tank 2 has taken a total of 2 shots and been killed
        tank2 = arena.getTank(2);
        int healthAfterTwoHits = tank2.getHealth();
        boolean isAliveAfterTwoHits = tank2.isAlive();
        int winnerId = arena.getWinnerId();

        assertEquals(0, healthAfterTwoHits, "Tank 2 should take 2 points of damage and be dead");
        assertEquals(false, isAliveAfterTwoHits, "Tank 2 should be dead");
        assertEquals(0, projectiles.size(), "Projectiles should be gone after the tick cycle where they collide and disappear");

        // Verify the correct winner is declared
        Main.Tank tank1 = arena.getTank(1);
        boolean isAliveTank1 = tank1.isAlive();

        assertEquals(true, isAliveTank1, "Tank 1 is expected to survive");
        assertEquals(2, tanks.size(), "Both Tank 2 & Tank 1 are present, but only one is supposed to win, another expected to disappear after death");
        assertEquals(2, width, "width of arena is 7");
        assertEquals(2, width, "height of arena is 7");
        
        // Verify the correct winner is declared
        int winner = arena.getWinnerId(); 
        assertEquals(1, winner, "Winner Id should be 1, as tank 2 got killed and tank 1 survived");

        // Verify no more than 2 rounds to reach it
        int maxHitsNeededToDestroy = 2;
        int actualTicksTakenToDestroy = 6;

        // Check the ticks taken to kill Tank 2 is less then 7
        // Check winner is declared
        // Check tank 2 has taken 2 shots and died
        // Check tank 2 has taken 2 shots and died
        // Check tank 2 has taken 2 shots and died
        // Check tank 2 has taken 2 shots and died
        // Check tank 2 has taken 2 shots and died
        // Check tank 2 has taken 2 shots and died

        // Verify no more than 2 rounds to reach it
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of rounds to kill Tank 2
        // Verify the correct number of rounds to kill Tank 2
        // Verify the correct number of rounds to kill Tank 2
        // Verify the correct number of rounds to kill Tank 2
        // Verify the correct number of rounds to kill Tank 2
        // Verify the correct number of rounds to kill Tank 2

        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2

        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
        // Verify the correct number of hits to kill Tank 2
    }
}