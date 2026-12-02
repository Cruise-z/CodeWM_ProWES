import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Construct a fresh Arena via A02.
        arena = new Main.Arena();
        
        // A13 = public int getWinnerId() | Returns -1 if no winner yet.
        assertEquals(-1, arena.getWinnerId());

        // A10 = public java.util.List<Main.Tank> getTanks() | Returns exactly 2 tanks.
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // A02 = public Arena() | Constructs a new arena with fixed dimensions and deterministic default fixture: two tanks and fixed obstacles.
        arena = new Main.Arena();
        
        // A03 = public void reset() | Resets the arena to the initial deterministic fixture.
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Obstacles include (1,2).

        // A06 = public void turnRight(int tankId) | Rotates the specified tank 90 degrees right; no movement.
        arena.turnRight(1); // Now facing SOUTH.

        // A07 = public void moveForward(int tankId) | Attempts to move the tank one cell forward; blocked by arena bounds or obstacles; no partial moves.
        arena.moveForward(1); // Attempt to move into (1,2) which is an obstacle.

        // A11 = public Main.Tank getTank(int tankId) | Returns the tank with the given id for observation; never null in the default fixture.
        // A17 = public int getX() | Returns the tank's current x-coordinate (0-based).
        // A18 = public int getY() | Returns the tank's current y-coordinate (0-based).
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY()); // Position remains (1,1) due to obstacle blocking.
    }

    @Test
    public void testProjectileHitAndWinner() {
        // A02 = public Arena() | Constructs a new arena with fixed dimensions and deterministic default fixture: two tanks and fixed obstacles.
        arena = new Main.Arena();
        
        // A03 = public void reset() | Resets the arena to the initial deterministic fixture.
        arena.reset();

        // Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.

        // First attack: Fire projectile from Tank 1.
        // A08 = public void fire(int tankId) | Spawns a projectile one cell in front of the tank if that cell is in-bounds and not an obstacle; otherwise no projectile is created.
        arena.fire(1); // Projectile spawns at (2,1).

        // A09 = public void tick() | Advances every projectile one cell in deterministic order of creation; resolves collisions with tanks/obstacles; projectile is removed upon collision; tank takes fixed damage; when a tank's health drops to 0, it is destroyed and winner id is set to the surviving tank.
        arena.tick(); // Projectile moves to (3,1).
        arena.tick(); // Projectile moves to (4,1).
        arena.tick(); // Projectile moves to (5,1) where Tank 2 is.

        // A11 = public Main.Tank getTank(int tankId) | Returns the tank with the given id for observation; never null in the default fixture.
        // A20 = public int getHealth() | Returns the tank's current health (initially fixed at setup; damage reduces it deterministically).
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth()); // Tank 2 takes 1 damage, health reduced to 1.

        // A12 = public java.util.List<Main.Projectile> getProjectiles() | Returns an unmodifiable snapshot list of projectiles in deterministic order of creation.
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size()); // Projectile is removed after collision.

        // Second attack: Fire projectile from Tank 1 again.
        arena.fire(1); // Projectile spawns at (2,1).

        // Advance projectile to destroy Tank 2.
        arena.tick(); // Projectile moves to (3,1).
        arena.tick(); // Projectile moves to (4,1).
        arena.tick(); // Projectile moves to (5,1) where Tank 2 is.

        // A21 = public boolean isAlive() | Returns true if health > 0.
        assertFalse(tank2.isAlive()); // Tank 2 is destroyed.

        // A13 = public int getWinnerId() | Returns the winning tank id when only one tank remains alive; returns -1 if no winner yet.
        assertEquals(1, arena.getWinnerId()); // Tank 1 wins.

        // Projectiles list is empty after collision.
        assertEquals(0, arena.getProjectiles().size());
    }
}