
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Main.main returns without side effects
    // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
    // A10 | Main.Arena | public List<Tank> getTanks() | Returns list of tanks
    // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id if any

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
    // A05 | Main.Arena | public void turnRight(int tankId) | Rotate specified tank 90 degrees right
    // A07 | Main.Arena | public void moveForward(int tankId) | Attempt to move the tank forward
    // A11 | Main.Arena | public Tank getTank(int tankId) | Returns specified tank
    // A14 | Main.Arena | public boolean isObstacle(int x, int y) | Returns if cell is obstacle
    // A17 | Main.Arena | public int getX() | Returns the tank's current x-coordinate
    // A18 | Main.Arena | public int getY() | Returns the tank's current y-coordinate

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();

        // Initial state check
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX()); 
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());

        // Rotate and try moving into obstacle
        arena.turnRight(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection());

        arena.moveForward(1);
        assertEquals(Main.Direction.SOUTH, tank1.getDirection());

        // Check position did not change after attempting move into obstacle
        assertEquals(1, tank1.getX()); 
        assertEquals(1, tank1.getY());
    }

    // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
    // A08 | Main.Arena | public void fire(int tankId) | Spawns a projectile in front of specified tank
    // A09 | Main.Arena | public void tick() | Advances every projectile and resolves collisions
    // A11 | Main.Arena | public Tank getTank(int tankId) | Returns specified tank
    // A12 | Main.Arena | public List<Projectile> getProjectiles() | Returns list of projectiles
    // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id if any
    // A20 | Main.Tank | public int getHealth() | Returns the tank's health

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();

        // Initial check for both tanks and no projectiles
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX()); 
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());

        Main.Tank tank2 = arena.getTank(2);
        assertEquals(5, tank2.getX()); 
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());

        assertEquals(0, arena.getProjectiles().size());
        assertEquals(-1, arena.getWinnerId());

        // Tank 1 fires at tank 2, first shot
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());

        // Advance tick 3 times for the projectile to reach tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        assertEquals(0, arena.getProjectiles().size());
        assertEquals(1, tank2.getHealth()); 

        // Tank 1 fires at tank 2, second shot
        arena.fire(1);
        assertEquals(1, arena.getProjectiles().size());
        assertEquals(Main.Direction.EAST, arena.getProjectiles().get(0).getDirection());

        // Advance tick 3 times for the projectile to reach tank 2
        for (int i = 0; i < 3; i++) {
            arena.tick();
        }

        assertEquals(0, arena.getProjectiles().size());
        assertEquals(false, tank2.isAlive()); 
        assertEquals(1, arena.getWinnerId());
    }
}