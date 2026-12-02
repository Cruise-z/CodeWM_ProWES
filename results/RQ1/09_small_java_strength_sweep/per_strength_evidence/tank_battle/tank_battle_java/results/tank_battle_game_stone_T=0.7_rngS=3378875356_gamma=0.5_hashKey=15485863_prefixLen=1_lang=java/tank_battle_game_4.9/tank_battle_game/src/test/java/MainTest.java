import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        this.arena = new Main.Arena();
        this.arena.reset();
    }

    @Test
    public void testMainEntry() {
        assertEquals(-1, arena.getWinnerId());
        assertEquals(2, arena.getTanks().size());
    }

    @Test
    public void testMovementObstacleBlocking() {
        this.arena.getTank(1).setDirection(Main.Direction.SOUTH);
        this.arena.moveForward(1);
        assertEquals(1, this.arena.getTank(1).getX());
        assertEquals(1, this.arena.getTank(1).getY());
    }

    @Test
    public void testProjectileHitAndWinner() {
        this.arena.fire(1);
        for (int i = 0; i < 3; i++) {
            this.arena.tick();
        }
        assertEquals(1, this.arena.getTank(2).getHealth());
        assertEquals(1, this.arena.getProjectiles().size());

        this.arena.fire(1);
        for (int i = 0; i < 3; i++) {
            this.arena.tick();
        }
        assertEquals(false, this.arena.getTank(2).isAlive());
        assertEquals(1, this.arena.getWinnerId());
        assertEquals(0, this.arena.getProjectiles().size());
    }

    @Test
    public void testTurnMethods() {
        assertEquals(Main.Direction.SOUTH, this.arena.getTank(1).getDirection());
        this.arena.turnLeft(1);
        assertEquals(Main.Direction.EAST, this.arena.getTank(1).getDirection());
        
        this.arena.getTank(1).setDirection(Main.Direction.SOUTH);
        this.arena.turnRight(1);
        assertEquals(Main.Direction.WEST, this.arena.getTank(1).getDirection());
    }

    @Test
    public void testMoveForwardBoundsChecking() {
        this.arena.getTank(1).setPosition(new Point(6, 0));
        this.arena.getTank(1).setDirection(Main.Direction.EAST);
        this.arena.moveForward(1);
        assertEquals(6, this.arena.getTank(1).getX());
        
        this.arena.getTank(1).setPosition(new Point(6, 0));
        this.arena.getTank(1).setDirection(Main.Direction.SOUTH);
        this.arena.moveForward(1);
        assertEquals(1, this.arena.getTank(1).getY());
    }

    @Test
    public void testMoveForwardObstacleChecking() {
        this.arena.getTank(1).setPosition(new Point(1, 0));
        this.arena.getTank(1).setDirection(Main.Direction.SOUTH);
        this.arena.moveForward(1);
        assertEquals(1, this.arena.getTank(1).getY());
    }

    @Test
    public void testIllegalTankId() {
        assertThrows(IllegalArgumentException.class, () -> this.arena.getTank(10));
        assertThrows(IllegalArgumentException.class, () -> this.arena.moveForward(10));
        assertThrows(IllegalArgumentException.class, () -> this.arena.fire(10));
        assertThrows(IllegalArgumentException.class, () -> this.arena.turnLeft(10));
        assertThrows(IllegalArgumentException.class, () -> this.arena.turnRight(10));
    }

    @Test
    public void testProjectileCreation() {
        this.arena.fire(1);
        assertEquals(1, this.arena.getProjectiles().size());
        assertEquals(2, this.arena.getProjectiles().get(0).getX());
        assertEquals(1, this.arena.getProjectiles().get(0).getY());
    }

    @Test
    public void testProjectileRemovalOnObstacleCollision() {
        this.arena.fire(1);
        this.arena.getProjectile(0).setPosition(new Point(1, 2));
        this.arena.tick();
        assertEquals(0, this.arena.getProjectiles().size());
    }

    @Test
    public void testProjectileRemovalOnArenaBoundaryCollision() {
        this.arena.fire(1);
        this.arena.getProjectile(0).setPosition(new Point(7, 0));
        this.arena.tick();
        assertEquals(0, this.arena.getProjectiles().size());
    }

    @Test
    public void testProjectileRemovalOnTankCollision() {
        this.arena.fire(1);
        for (int i = 0; i < 3; i++) {
            this.arena.tick();
        }
        assertEquals(1, this.arena.getWinnerId());
    }

    @Test
    public void testWinnerStateAfterAllTanksDestroyedExceptOne() {
        this.arena.fire(1);
        for (int i = 0; i < 3; i++) {
            this.arena.tick();
        }
        assertEquals(1, this.arena.getWinnerId());

        this.arena.reset();
        this.arena.getTanks().remove(1); // Remove Tank 2 manually to test edge case
        assertEquals(1, this.arena.getWinnerId());

        this.arena.reset();
        this.arena.getTanks().remove(2); // Remove Tank 1 manually to test edge case
        assertEquals(2, this.arena.getWinnerId());
    }
}