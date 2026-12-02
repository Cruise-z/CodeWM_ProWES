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

        // Arrange (Recreate the same state)
        Main.Arena testArena = new Main.Arena();

        // Assert
        assertEquals(-1, testArena.getWinnerId());
        List<Main.Tank> tanks = testArena.getTanks();
        assertEquals(2, tanks.size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Arrange
        arena.turnRight(1);
        int xInitial = arena.getTank(1).getX();
        int yInitial = arena.getTank(1).getY();

        // Act
        arena.moveForward(1);
        int xAfterMove = arena.getTank(1).getX();
        int yAfterMove = arena.getTank(1).getY();

        // Assert
        assertEquals(xInitial, xAfterMove);
        assertEquals(yInitial, yAfterMove);
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Arrange
        int healthInitialTank2 = arena.getTank(2).getHealth();
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        int healthAfterFirstHit = arena.getTank(2).getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Assert first hit
        assertEquals(2, healthInitialTank2);
        assertEquals(1, healthAfterFirstHit);
        assertEquals(0, projectiles.size());

        // Arrange for second hit
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean isAliveTank2 = arena.getTank(2).isAlive();
        int winnerId = arena.getWinnerId();
        List<Main.Projectile> projectilesSecondRound = arena.getProjectiles();

        // Assert second hit
        assertEquals(false, isAliveTank2);
        assertEquals(1, winnerId);
        assertEquals(0, projectilesSecondRound.size());
    }

    @Test
    public void testInvalidTankIdOperations() {
        // Arrange & Assert for invalid tank id
        assertThrows(NullPointerException.class, () -> arena.turnLeft(3));
        assertThrows(NullPointerException.class, () -> arena.turnRight(3));
        assertThrows(NullPointerException.class, () -> arena.moveForward(3));
        assertThrows(NullPointerException.class, () -> arena.fire(3));
        assertThrows(NullPointerException.class, () -> arena.getTank(3));
    }
}