import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        Main.Game game = new Main.Game();

        assertEquals(Main.A02, game);
        assertEquals(Main.A06, 5, game.getBirdX());
        assertEquals(Main.A07, 50, game.getBirdY());
        assertEquals(Main.A08, 0, game.getVy());
        assertEquals(Main.A09, 0, game.getScore());
        assertFalse(Main.A10, game.isGameOver());
        assertEquals(Main.A12, 0, game.getPipeCount());
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();

        assertEquals(Main.A02, game);
        game.flap();
        assertEquals(Main.A04, game);
        assertEquals(Main.A08, -5, game.getVy());

        game.tick();
        assertEquals(Main.A05, game);
        assertEquals(Main.A08, -4, game.getVy()); // After first tick: vy += 1 -> -5 + 1 -> -4
        assertEquals(Main.A07, 46, game.getBirdY()); // birdY += vy -> 50 - 4 = 46
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        assertEquals(Main.A02, game);
        game.addPipeAt(6, 0, 10);
        assertEquals(Main.A11, game);
        assertEquals(Main.A12, 1, game.getPipeCount());

        game.tick();
        assertEquals(Main.A05, game);
        assertTrue(Main.A10, game.isGameOver(), "gameOver should be true after collision");
        assertEquals(Main.A06, 5, game.getBirdX()); // birdX remains constant
        assertEquals(Main.A07, 51, game.getBirdY()); // birdY += vy -> 50 -5 ->46, then after gravity 46+1 ->47, 47+1 ->48, 48+1 ->49, 49+1 ->50, 50+1 ->51
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        assertEquals(Main.A02, game);
        game.addPipeAt(5, 0, 100);
        assertEquals(Main.A11, game);
        assertEquals(Main.A12, 1, game.getPipeCount());

        game.tick(); // bird crosses the leading edge
        assertEquals(Main.A05, game);
        assertEquals(Main.A09, 0, game.getScore(), "Score should remain zero after first tick");

        game.tick(); // bird crosses the trailing edge
        assertEquals(Main.A09, 1, game.getScore(), "Score should be 1 after second tick");
        assertFalse(Main.A10, game.isGameOver(), "gameOver should be false after passing the pipe");
        assertEquals(Main.A07, 53, game.getBirdY()); // birdY += vy -> 46+1 ->47, 47+1 ->48, 48+1 ->49, 49+1 ->50, 50+1 ->51, 51+1 ->52, 52+1 ->53 
    }
}