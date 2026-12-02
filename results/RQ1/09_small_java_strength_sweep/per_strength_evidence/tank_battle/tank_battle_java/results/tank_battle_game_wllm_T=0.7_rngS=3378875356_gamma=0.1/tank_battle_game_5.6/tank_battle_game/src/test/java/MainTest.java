
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


public class MainTest {

    private Main.Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Main.Arena();
        arena.reset();
    }

    @Test
    @DisplayName("Entrypoint Wiring: check Main.main initializes Arena correctly")
    public void testMainEntry() {
        Main.main(new String[]{});
        Arena freshArena = new Main.Arena();
        
        assertEquals(freshArena.getWinnerId(), -1, "Initial winnerId should be -1");
        assertEquals(freshArena.getTanks().size(), 2, "Two tanks expected at the start");
    }

    @Test
    @DisplayName("Movement/Obstacle Blocking: Tank attempting to move into an obstacle remains in place")
    public void testMovementObstacleBlocking() {
        arena.turnRight(1); //转向 SOUTH
        arena.moveForward(1); // 尝试往前移动但会被阻拦，应该位置不会变动
        
        Main.Tank tank1 = arena.getTank(1);
        assertEquals(tank1.getX(), 1, "Tank 1 remains at the x coordinate 1 after attempting to move into obstacle");
        assertEquals(tank1.getY(), 1, "Tank 1 remains at the y coordinate 1 after attempting to move into obstacle");
    }

    @Test
    @DisplayName("Projectile Travel and Damage Leading to Winner: Firing tanks and causing multiple hits that destroys opposing tank")
    public void testProjectileHitAndWinner() {
        // 第一次击中敌方坦克，使其生命值减少一个，且击中的子弹会消失（tick 三次使弹到达位置后自动处理移除和减血过程）
        arena.fire(1); // 朝着坦克2发起一发子弹
        arena.tick();
        arena.tick();
        arena.tick();
        
        Main.Tank tank2 = arena.getTank(2);
        assertEquals(tank2.getHealth(), 1, "Tank 2 health should drop to 1 after first hit and projectile disappeared");

        // 第二枪命中，使其生命值归零，且击中的子兵再次自动处理移除和减血过程，且出现最终获胜者
        arena.fire(1); // 朝着坦克2发起一发子弹
        arena.tick();
        arena.tick();
        arena.tick();

        tank2 = arena.getTank(2);

        assertFalse(tank2.isAlive(), "Tank 2 health should drop to 0 after second hit and projectile disappeared");

        assertEquals(arena.getWinnerId(), 1, "Tank 1 becomes the winning tank after destroying Tank 2, hence winnerId=1");

        List<Main.Projectile> finalProjectiles = arena.getProjectiles();

        assertTrue(finalProjectiles.isEmpty(), "After resolving both projectiles' impacts there should be no active projectiles");

    }
}