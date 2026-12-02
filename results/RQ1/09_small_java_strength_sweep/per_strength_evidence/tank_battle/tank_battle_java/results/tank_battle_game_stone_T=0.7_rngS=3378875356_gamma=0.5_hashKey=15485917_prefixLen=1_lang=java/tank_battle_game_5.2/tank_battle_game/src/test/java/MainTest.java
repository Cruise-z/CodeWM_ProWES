import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();
        assertEquals(arena.getWinnerId(), -1, "Initial winner id should be -1.");
        List<Main.Tank> tanks = arena.getTanks();
        assertNotNull(tanks, "Should have a non-null list of tanks.");
        assertEquals(tanks.size(), 2, "Should have two tanks initially.");

        Main.Tank tank1 = arena.getTank(1);
        assertNotNull(tank1, "Should have a non-null tank with id 1.");
        assertEquals(tank1.getId(), 1, "First tank ID is 1.");
        assertEquals(tank1.getHealth(), 2, "First tank health is 2.");
        assertEquals(tank1.getDirection(), Main.Direction.EAST, "First tank facing east.");

        Main.Tank tank2 = arena.getTank(2);
        assertNotNull(tank2, "Should have a non-null tank with id 2.");
        assertEquals(tank2.getId(), 2, "Second tank ID is 2.");
        assertEquals(tank2.getHealth(), 2, "Second tank health is 2.");
        assertEquals(tank2.getDirection(), Main.Direction.WEST, "Second tank facing west.");
    }

    @Test
    public void testMovementObstacleBlocking() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        Main.Tank tank = arena.getTank(1);
        assertNotNull(tank, "Should have a non-null tank with id 1.");
        assertEquals(tank.getX(), 1, "Initial x-coordinate for tank 1 is 1.");
        assertEquals(tank.getY(), 1, "Initial y-coordinate for tank 1 is 1.");

        arena.turnRight(1);
        arena.moveForward(1);
        
        Main.Tank movedTank = arena.getTank(1);
        assertNotNull(movedTank, "Should have a non-null tank with id 1.");
        assertEquals(movedTank.getX(), 1, "X-coordinate remains 1 due to obstacle.");
        assertEquals(movedTank.getY(), 1, "Y-coordinate remains 1 due to obstacle.");
    }

    @Test
    public void testProjectileHitAndWinner() {
        Main.Arena arena = new Main.Arena();
        arena.reset();

        Main.Tank attacker = arena.getTank(1);
        Main.Tank defender = arena.getTank(2);
        
        assertNotNull(attacker, "Should have a non-null tank with id 1.");
        assertNotNull(defender, "Should have a non-null tank with id 2.");
        assertNotNull(attacker.getHealth(), "Attacker health is 2.");
        assertNotNull(defender.getHealth(), "Defender health is 2.");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        List<Main.Projectile> projectilesAfterOneAttack = arena.getProjectiles();
        assertNotNull(projectilesAfterOneAttack, "Should have a non-null list of projectiles");
        assertEquals(projectilesAfterOneAttack.size(), 0, "Projectile removed after hitting tank 2, health is reduced to 1.");

        Main.Tank damagedTank = arena.getTank(2);
        assertNotNull(damagedTank, "Should have a non-null tank with id 2 after being damaged by projectile.");
        assertFalse(damagedTank.isAlive(), "Defender with health 0 should be dead.");
        assertFalse(damagedTank.isAlive());

        Main.Tank remainingTank = arena.getTank(1);
        assertNotNull(remainingTank, "Should have a non-null tank with id 1 as last survivor.");
        assertTrue(remainingTank.isAlive());

        arena.reset();
        arena.reset();

        attacker = arena.getTank(1);
        defender = arena.getTank(2);

        assertNotNull(attacker, "Should have a non-null tank with id 1.");
        assertNotNull(defender, "Should have a non-null tank with id 2.");

        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();
        
        List<Main.Projectile> projectilesAfterOneAttack2 = arena.getProjectiles();
        assertNotNull(projectilesAfterOneAttack2, "Should have a non-null list of projectiles");
        assertEquals(projectilesAfterOneAttack2.size(), 0, "Projectile removed after hitting tank 2, health is reduced to 0");

        Main.Tank nowDeadTank = arena.getTank(2);
        assertNotNull(nowDeadTank, "Should have a non-null tank with id 2 after being damaged by projectile.");
        assertFalse(nowDeadTank.isAlive());

        Main.Tank winnerTank = arena.getTank(1);
        assertNotNull(winnerTank, "Should have a non-null tank with id 1 as last survivor.");
        assertTrue(winnerTank.isAlive());

        List<Main.Projectile> finalProjectiles = arena.getProjectiles();
        assertNotNull(finalProjectiles, "Should have a non-null list of final projectiles");
        assertEquals(finalProjectiles.size(), 0, "No projectiles remain after both attacks.");
       
       int winner = arena.getWinnerId();
       assertNotNull(winner, "Should have a winner.");
       assertTrue(winner == 1, "Expected winner to be tank 1.");
    }
}