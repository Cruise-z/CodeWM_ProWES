
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Entry point
    // A02 | Main.Arena | public Arena() | Constructs a new arena with default fixture
    // A10 | Main.Arena | public List<Tank> getTanks() | Returns list of tanks
    // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id
    
    @Test
    void testMainEntry() {
        // Arrange/Act: Initialize an Arena via Main.main and retrieve state
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Assert: Verify default state after construction
        assertEquals(-1, winnerId, "WinnerId should initially be -1 indicating no winner.");
        assertEquals(2, tanks.size(), "Arena should contain exactly 2 tanks.");
    }

    // A03 | Main.Arena | public void reset() | Resets the arena to the initial default fixture
    // A07 | Main.Arena | public void moveForward(int tankId) | Attempts to move the tank forward
    // A06 | Main.Arena | public void turnRight(int tankId) | Turns the tank 90 degrees right
    // A11 | Main.Arena | public Tank getTank(int tankId) | Returns the specified tank
    // A14 | Main.Arena | public boolean isObstacle(int x, int y) | Checks if there is an obstacle
    // A18 | Main.Tank | public int getY() | Returns the Y-coordinate of the tank
    // A17 | Main.Tank | public int getX() | Returns the X-coordinate of the tank
    
    @Test
    void testMovementObstacleBlocking() {
        // Arrange/Act: Initialize an Arena, reset, turn Tank 1 right then attempt to move it
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        int finalX = tank1.getX();
        int finalY = tank1.getY();
        boolean obstacleAtFinal = arena.isObstacle(finalX, finalY);

        // Assert: Verify that movement into obstacle fails
        assertEquals(1, finalX, "Tank 1's X-coordinate should remain 1.");
        assertEquals(1, finalY, "Tank 1's Y-coordinate should remain 1.");
        assertTrue(obstacleAtFinal, "There should be an obstacle where Tank 1 tried to move.");
    }

    // A03 | Main.Arena | public void reset() | Resets the arena to the initial default fixture
    // A08 | Main.Arena | public void fire(int tankId) | Spawns a projectile from the firing tank
    // A09 | Main.Arena | public void tick() | Advances every projectile and resolves collisions
    // A11 | Main.Arena | public Tank getTank(int tankId) | Returns the specified tank
    // A20 | Main.Tank | public int getHealth() | Returns the health of the tank
    // A21 | Main.Tank | public boolean isAlive() | Returns if the tank is alive
    // A12 | Main.Arena | public List<Projectile> getProjectiles() | Returns list of projectiles
    
    @Test
    void testProjectileHitAndWinner() {
        // Arrange/Act: Initialize an Arena, reset, perform two attacks from Tank 1 to Tank 2, check health/winner
        Main.Arena arena = new Main.Arena();
        arena.reset();

        // Attack 1
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectiles
        }
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 should have 1 remaining health after the first hit.");

        // Attack 2
        arena.fire(1);
        for (int i = 0; i < 3; i++) {
            arena.tick(); // Advance projectiles
        }
        assertEquals(false, tank2.isAlive(), "Tank 2 should no longer be alive after the second hit.");

        // Check winner and projectiles
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be declared the winner.");
        assertEquals(true, arena.getProjectiles().isEmpty(), "All projectiles should have been removed after collisions.");
    }
}