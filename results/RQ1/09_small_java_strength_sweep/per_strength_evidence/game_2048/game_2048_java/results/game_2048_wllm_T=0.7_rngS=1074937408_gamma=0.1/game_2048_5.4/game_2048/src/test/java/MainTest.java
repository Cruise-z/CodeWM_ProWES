
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        assertNotNull(game);
        int[][] board = game.getBoard();
        assertNotNull(board);
        assertEquals(4, board.length);
        assertEquals(4, board[0].length);

        int nonZeroTileCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = new int[][] {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // spawn disabled
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] expectedBoardAfterMove = new int[][] {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoardAfterMove, game.getBoard());
        assertEquals(4, game.getScore()); // 4 + 0 merged results in a merge score of 4
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, true); // spawn enabled
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] expectedBoardAfterMove = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoardAfterMove, game.getBoard());
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = new int[][] {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // spawn disabled
        assertTrue(game.isWon());
    }
}