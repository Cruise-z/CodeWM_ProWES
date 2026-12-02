import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        Main.main(new String[]{}); // Call main to ensure no exceptions
        Main.Arena arena = new Main.Arena(); // Construct a fresh Arena
        assertEquals(-1, arena.getWinnerId(), "Initial winnerId should be -1");
        assertEquals(2, arena.getTanks().size(), "Initial number of tanks should be 2");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena(); // Construct a fresh Arena
        arena.reset(); // Reset to default state

        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Initial x position should be 1");
        assertEquals(1, tank1.getY(), "Initial y position should be 1");

        arena.turnRight(1); // Change direction to south
        assertEquals(Main.Direction.SOUTH, tank1.getDirection(), "Direction should change to south after turning right");

        arena.moveForward(1); // Attempt to move forward into obstacle
        assertEquals(1, tank1.getX(), "X position should remain 1 due to obstacle");
        assertEquals(1, tank1.getY(), "Y position should remain 1 due to obstacle");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena(); // Construct a fresh Arena
        arena.reset(); // Reset to default state

        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        assertEquals(2, tank1.getHealth(), "Initial health for Tank 1 should be 2");
        assertEquals(2, tank2.getHealth(), "Initial health for Tank 2 should be 2");

        arena.fire(1); // Fire from tank 1
        assertEquals(1, arena.getProjectiles().size(), "One projectile should exist");

        arena.tick(); // Advance projectile
        assertEquals(1, arena.getProjectiles().size(), "Projectile should not move yet, still within range");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should not move yet, still within range");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should not move yet, still within range");

        assertEquals(1, tank2.getHealth(), "Tank 2 health should drop by 1 due to hit");
        assertTrue(tank2.isAlive(), "Tank 2 should still be alive");

        arena.fire(1); // Fire from tank 1 again
        assertEquals(1, arena.getProjectiles().size(), "One projectile should exist");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should not move yet, still within range");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should not move yet, still within range");

        arena.tick();
        assertEquals(1, arena.getProjectiles().size(), "Projectile should not move yet, still within range");

        assertEquals(0, tank2.getHealth(), "Tank 2 health should drop by 1 due to second hit");
        assertFalse(tank2.isAlive(), "Tank 2 should now be destroyed");

        assertEquals(1, arena.getWinnerId(), "Tank 1 should be the winner");

        assertEquals(0, arena.getProjectiles().size(), "All projectiles should have been removed");
    }
}