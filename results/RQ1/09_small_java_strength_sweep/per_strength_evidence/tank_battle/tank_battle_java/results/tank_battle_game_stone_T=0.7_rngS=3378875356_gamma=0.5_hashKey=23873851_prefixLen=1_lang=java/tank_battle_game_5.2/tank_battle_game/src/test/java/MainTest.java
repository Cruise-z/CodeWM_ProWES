import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    public void testMainEntry() {
        // Arrange & Act
        Main.main(new String[]{});

        // Arrange
        arena = new Main.Arena();

        // Assert
        assertEquals(-1, arena.getWinnerId());
        List<Main.Tank> tanks = arena.getTanks();
        assertEquals(2, tanks.size());

        // Verify Tank 1
        Main.Tank tank1 = tanks.get(0);
        assertEquals(1, tank1.getId());
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        assertEquals(2, tank1.getHealth());
        assertEquals(true, tank1.isAlive());

        // Verify Tank 2
        Main.Tank tank2 = tanks.get(1);
        assertEquals(2, tank2.getId());
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
        assertEquals(2, tank2.getHealth());
        assertEquals(true, tank2.isAlive());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Arrange
        arena.turnRight(1); // Tank 1 is facing SOUTH

        // Act
        arena.moveForward(1);

        // Assert
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Arrange & Fire first projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Assert first hit
        Main.Tank tank2 = arena.getTank(2);
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(1, tank2.getHealth());
        assertEquals(0, projectiles.size());

        // Arrange & Fire second projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Assert winner
        tank2 = arena.getTank(2);
        projectiles = arena.getProjectiles();
        assertEquals(false, tank2.isAlive());
        assertEquals(1, arena.getWinnerId());
        assertEquals(0, projectiles.size());
    }
}