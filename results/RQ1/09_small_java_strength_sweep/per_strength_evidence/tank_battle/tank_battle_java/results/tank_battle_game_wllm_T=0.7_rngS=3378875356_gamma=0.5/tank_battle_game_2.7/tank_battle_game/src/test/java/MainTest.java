
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // A01 = public static void main(String[] args)
        // A02 = public Arena()
        // A13 = public int getWinnerId()
        // A10 = public java.util.List<Main.Tank> getTanks()

        Main.main(new String[]{});

        Main.Arena arena = new Main.Arena();

        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks at the start of the game");
    }

    @Test
    void testMovementObstacleBlocking() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A06 = public void turnRight(int tankId)
        // A07 = public void moveForward(int tankId)
        // A11 = public Main.Tank getTank(int tankId)
        // A17 = public int getX()
        // A18 = public int getY()

        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Turning Tank 1 (id=1) from EAST to SOUTH
        arena.turnRight(1);

        // Trying to move Tank 1 forward into the obstacle at (1,2)
        arena.moveForward(1);

        Main.Tank tank = arena.getTank(1);

        assertEquals(1, tank.getX(), "Tank 1's x-coordinate should remain at 1");
        assertEquals(1, tank.getY(), "Tank 1's y-coordinate should remain at 1");
    }

    @Test
    void testProjectileHitAndWinner() {
        // A02 = public Arena()
        // A03 = public void reset()
        // A08 = public void fire(int tankId)
        // A09 = public void tick()
        // A11 = public Main.Tank getTank(int tankId)
        // A20 = public int getHealth()
        // A21 = public boolean isAlive()
        // A12 = public java.util.List<Main.Projectile> getProjectiles()
        // A13 = public int getWinnerId()

        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: Tank 1 fires at Tank 2
        arena.fire(1);

        // Advancing the game 3 ticks to move the projectile into Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        Main.Tank tank2 = arena.getTank(2);

        assertEquals(1, tank2.getHealth(), "After first hit, Tank 2's health should be 1");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after hitting Tank 2");

        // Second attack: Tank 1 fires at Tank 2 again
        arena.fire(1);

        // Advancing the game 3 ticks to move the projectile into Tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        assertFalse(tank2.isAlive(), "After second hit, Tank 2 should be dead");
        assertEquals(1, arena.getWinnerId(), "The winner should be Tank 1");
        assertEquals(0, arena.getProjectiles().size(), "There should be no projectiles remaining after hitting Tank 2");
    }
}