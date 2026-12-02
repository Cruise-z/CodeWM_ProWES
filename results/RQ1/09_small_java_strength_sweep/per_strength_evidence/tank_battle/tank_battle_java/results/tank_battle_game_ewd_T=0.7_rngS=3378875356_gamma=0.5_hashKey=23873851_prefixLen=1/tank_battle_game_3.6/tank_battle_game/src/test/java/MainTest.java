import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Calls
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        int winnerId = arena.getWinnerId();
        List<Main.Tank> tanks = arena.getTanks();

        // Expected
        assertEquals(-1, winnerId, "Initial winnerId should be -1");
        assertEquals(2, tanks.size(), "There should be two tanks in the default fixture");
    }

    @Test
    void testMovementObstacleBlocking() {
        // Calls
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.turnRight(1);
        arena.moveForward(1);
        Main.Tank tank1 = arena.getTank(1);
        int x = tank1.getX();
        int y = tank1.getY();

        // Expected
        assertEquals(1, x, "Tank should remain at x=1 after attempting to move into obstacle at x=1, y=2");
        assertEquals(1, y, "Tank should remain at y=1 after attempting to move into obstacle at x=1, y=2");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Calls
        Main.Arena arena = new Main.Arena();
        arena.reset();
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        Main.Tank tank2 = arena.getTank(2);
        int healthAfterFirstHit = tank2.getHealth();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(1, healthAfterFirstHit, "Tank 2 should have health 1 after being hit once");

        // Calls for second projectile
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        boolean isAliveAfterSecondHit = tank2.isAlive();
        int winnerId = arena.getWinnerId();
        int projectilesSizeAfterSecondHit = projectiles.size();

        // Expected
        assertFalse(isAliveAfterSecondHit, "Tank 2 should be destroyed after being hit twice");
        assertEquals(1, winnerId, "Winner should be tank 1 after tank 2 is destroyed");
        assertEquals(0, projectilesSizeAfterSecondHit, "No projectiles should remain after collisions");
    }

    @Test
    void testIsObstacle() {
        // Calls
        Main.Arena arena = new Main.Arena();

        // Expected
        assertTrue(arena.isObstacle(1, 2), "There should be an obstacle at x=1, y=2");
        assertFalse(arena.isObstacle(2, 2), "There should be no obstacle at x=2, y=2");
    }

    @Test
    void testGetters() {
        // Calls
        Main.Arena arena = new Main.Arena();
        arena.reset();
        Main.Tank tank1 = arena.getTank(1);
        Main.Tank tank2 = arena.getTank(2);

        // Expected
        assertEquals(1, tank1.getId(), "Tank 1 ID should be 1");
        assertEquals(5, tank2.getId(), "Tank 2 ID should be 2");
        assertEquals(2, tank1.getHealth(), "Initial health for tank 1 should be 2");
        assertEquals(2, tank2.getHealth(), "Initial health for tank 2 should be 2");
    }

    @Test
    void testTickRemovesProjectile() {
        // Calls
        Main.Arena arena = new Main.Arena();
        arena.fire(1);
        arena.fire(2);
        arena.tick();
        arena.tick();
        arena.tick();
        arena.tick();
        arena.tick();
        arena.tick();
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(0, projectiles.size(), "Projectiles should be removed after reaching the boundary or hitting tanks");
    }

    @Test
    void testFireDoesNotSpawnOutOfBoundProjectile() {
        // Calls
        Main.Arena arena = new Main.Arena();
        Main.Tank tank1 = arena.getTank(1);
        tank1.setDirection(Main.Direction.NORTH);
        tank1.setY(0);
        arena.fire(1);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(0, projectiles.size(), "No projectile should be spawned if the target cell is out of bounds");

        // Reset position and direction for tank 2
        Main.Tank tank2 = arena.getTank(2);
        tank2.setDirection(Main.Direction.SOUTH);
        tank2.setY(6);
        arena.fire(2);
        List<Main.Projectile> projectilesAfterReset = arena.getProjectiles();

        // Expected
        assertEquals(0, projectilesAfterReset.size(), "No projectile should be spawned if the target cell is out of bounds after resetting direction");
    }

    @Test
    void testFireDoesNotSpawnAtObstacle() {
        // Calls
        Main.Arena arena = new Main.Arena();
        Main.Tank tank1 = arena.getTank(1);
        tank1.setDirection(Main.Direction.EAST);
        tank1.setX(0);
        tank1.setY(2);
        arena.fire(1);
        List<Main.Projectile> projectiles = arena.getProjectiles();

        // Expected
        assertEquals(0, projectiles.size(), "No projectile should be spawned if the target cell is an obstacle");

        // Reset position and direction for tank 2
        Main.Tank tank2 = arena.getTank(2);
        tank2.setDirection(Main.Direction.WEST);
        tank2.setX(2);
        tank2.setY(2);
        arena.fire(2);
        List<Main.Projectile> projectilesAfterReset = arena.getProjectiles();

        // Expected
        assertEquals(0, projectilesAfterReset.size(), "No projectile should be spawned if the target cell is an obstacle after resetting direction");
    }
}