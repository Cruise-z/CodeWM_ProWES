import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after single merge move is incorrect.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after single merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after no-op move should remain unchanged.");
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon(), "isWon should return true when a 2048 tile exists.");

        int[][] losingBoard = {
            {2, 4, 8, 16},
            {32, 64, 128, 256},
            {512, 1024, 2048, 4096},
            {8192, 16384, 32768, 65536}
        };
        game.setBoardFixture(losingBoard, false);
        assertFalse(game.isWon(), "isWon should return false when no 2048 tile exists.");
    }
}