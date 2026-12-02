import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        // Construct a fresh Arena via A02
        Arena freshArena = new Main.Arena();
        
        // Verify getWinnerId().expected returns -1
        assertEquals(-1, freshArena.getWinnerId(), "Winner ID should be -1 after reset");
        
        // Verify getTanks().expected returns exactly 2 tanks
        List<Main.Tank> tanks = freshArena.getTanks();
        assertEquals(2, tanks.size(), "There should be exactly 2 tanks after reset");
    }

    @Test
    public void testMovementObstacleBlocking() {
        // Reset fixture: Tank 1 at (1,1), facing EAST. Obstacles include (1,2).
        arena.reset();

        // Turn Tank 1 south (A06)
        arena.turnRight(1);

        // Move Tank 1 forward, which should try to enter obstacle at (1,2) (A07)
        arena.moveForward(1);

        // Verify getTank(1).getX(), getY().expected returns (1,1)
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(1, tank1.getX(), "Tank 1 X coordinate should remain 1 after blocked move");
        assertEquals(1, tank1.getY(), "Tank 1 Y coordinate should remain 1 after blocked move");
    }

    @Test
    public void testProjectileHitAndWinner() {
        // Reset fixture: Tank 1 at (1,1), facing EAST. Tank 2 at (5,1), facing WEST. Both with health=2.
        arena.reset();

        // Fire one projectile from Tank 1 into position ahead in a free space (A08)
        arena.fire(1);

        // Execute projectile advance once and remove an obstale blocking, damaging Tank 2
        arena.tick(); // first advancing from (2,1)
        arena.tick(); // moving forward, damaging Tank 2, which gets health==1 after first hit.
        arena.tick(); // moving forward, out of boundaries.

        // Verify getTank(2).getHealth().expected returns 1 after first hit.
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(1, tank2.getHealth(), "Tank 2 health should be reduced to 1 after first hit");

        // Verify getProjectiles().expected returns empty projectiles list
        List<Main.Projectile> projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Explosion after first hit is executed.");

        // Execute projectile advance once and remove an obstale blocking, damaging Tank 2
        arena.fire(1);
        arena.tick(); // first advancing from (2,1)
        arena.tick(); // moving forward, damaging Tank 2, which gets health==0 after second hit.
        arena.tick(); // moving forward, out of boundaries.

        // Verify getTank(2).isAlive().expected returns false after second hit.
        assertFalse(tank2.isAlive(), "Tank 2 should be destroyed after second hit");

        // Verify getWinnerId().expected returns expected winning Tank 1 after destroying any opposition forces
        assertEquals(1, arena.getWinnerId(), "Tank 1 should be recorded as the winner with id = 1 after destroying any opposition forces");

        // Verify getProjectiles().expected returns empty projectiles list
        projectiles = arena.getProjectiles();
        assertEquals(0, projectiles.size(), "Explosion after second hit is executed.");
    }
}