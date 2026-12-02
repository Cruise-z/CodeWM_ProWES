
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Main.main returns without side effects
    // A02 | Main.Arena | public Arena() | Construct a default Arena
    // A13 | Main.Arena | public int getWinnerId() | Check winner ID
    // A10 | Main.Arena | public List<Tank> getTanks() | Check tanks list
    @Test
    void testMainEntry() {
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    // A02 | Main.Arena | public Arena() | Construct a default Arena
    // A03 | Main.Arena | public void reset() | Reset the arena to the initial fixture
    // A06 | Main.Arena | public void turnRight(int tankId) | Rotate a tank
    // A07 | Main.Arena | public void moveForward(int tankId) | Attempt to move the tank
    // A11 | Main.Arena | public Tank getTank(int tankId) | Get tank details
    // A17 | Main.Arena | public int getX() | Check tank's X coordinate
    // A18 | Main.Arena | public int getY() | Check tank's Y coordinate
    @Test
    void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1); // Tank 1 turns from EAST to SOUTH
        arena.moveForward(1); // Attempt to move into obstacle at (1, 2)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX()); // Expected X coordinate remains 1
        assertEquals(1, tank1.getY()); // Expected Y coordinate remains 1
    }

    // A02 | Main.Arena | public Arena() | Construct a default Arena
    // A03 | Main.Arena | public void reset() | Reset the arena to the initial fixture
    // A08 | Main.Arena | public void fire(int tankId) | Fire a projectile from tank
    // A09 | Main.Arena | public void tick() | Advance projectiles
    // A11 | Main.Arena | public Tank getTank(int tankId) | Get tank details
    // A20 | Main.Arena | public int getHealth() | Check tank's health
    // A21 | Main.Arena | public boolean isAlive() | Check tank's alive state
    // A12 | Main.Arena | public List<Projectile> getProjectiles() | Check projectiles list
    // A13 | Main.Arena | public int getWinnerId() | Check winner ID
    @Test
    void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // First attack: fire projectile from Tank 1
        arena.fire(1);
        arena.tick(); // Advance once
        assertEquals(1, arena.getTank(2).getHealth()); // Tank 2 health should now be 1
        assertEquals(1, arena.getProjectiles().size()); // Still 1 projectile in transit

        // Complete first projectile's travel path
        for (int i = 0; i < 2; i++) {
            arena.tick(); // Advance to collision with Tank 2
        }
        assertEquals(0, arena.getProjectiles().size()); // Projectiles should now be empty

        // Second attack: fire projectile from Tank 1
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance to collision with Tank 2
        }
        assertEquals(false, arena.getTank(2).isAlive()); // Tank 2 should now be destroyed
        assertEquals(1, arena.getWinnerId()); // Tank 1 wins
        assertEquals(0, arena.getProjectiles().size()); // Projectiles should still be empty
    }
}