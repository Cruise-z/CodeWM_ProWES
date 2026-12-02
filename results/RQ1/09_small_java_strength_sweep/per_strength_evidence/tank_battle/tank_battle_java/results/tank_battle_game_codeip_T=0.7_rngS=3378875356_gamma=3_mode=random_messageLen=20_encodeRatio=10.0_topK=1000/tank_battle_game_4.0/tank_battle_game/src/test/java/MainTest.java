
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Main.main returns without side effects
    // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
    // A10 | Main.Arena | public List<Tank> getTanks() | Returns an unmodifiable snapshot list of tanks
    // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id if one exists
    @Test
    void testMainEntry() {
        // Fixture
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Expected: No exception, getWinnerId() returns -1, getTanks().size() returns 2
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
    // A06 | Main.Arena | public void turnRight(int tankId) | Rotates the specified tank 90 degrees right
    // A07 | Main.Arena | public void moveForward(int tankId) | Attempts to move the tank forward
    // A11 | Main.Arena | public Tank getTank(int tankId) | Returns the tank with the given id
    // A17 | Main.Tank | public int getX() | Returns the tank's current x-coordinate
    // A18 | Main.Tank | public int getY() | Returns the tank's current y-coordinate
    @Test
    void testMovementObstacleBlocking() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Actions: Turn Tank 1 to face south, attempt to move into obstacle
        arena.turnRight(1);
        arena.moveForward(1);

        // Expected: Tank 1's coordinates are unchanged
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
    // A08 | Main.Arena | public void fire(int tankId) | Spawns a projectile in front of the tank
    // A09 | Main.Arena | public void tick() | Advances every projectile and resolves collisions
    // A11 | Main.Arena | public Tank getTank(int tankId) | Returns the tank with the given id
    // A12 | Main.Arena | public List<Projectile> getProjectiles() | Returns an unmodifiable snapshot list of projectiles
    // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id if one exists
    // A20 | Main.Tank | public int getHealth() | Returns the tank's health (initially fixed; damage reduces it deterministically)
    // A21 | Main.Tank | public boolean isAlive() | Returns if the tank is still alive
    @Test
    void testProjectileHitAndWinner() {
        // Fixture
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Action 1st attack: Fire from Tank 1, move projectile towards Tank 2, resolve collision, check health reduction and projectile removal
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Expected after first hit: Tank 2 health = 1, no projectiles remaining
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth());
        assertEquals(0, arena.getProjectiles().size());

        // Action 2nd attack: Repeat process
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        // Expected after second hit: Tank 2 is dead, Tank 1 is winner, no projectiles remaining
        assertEquals(false, tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, arena.getProjectiles().size());
    }
}