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
        int[][] board = game.getBoard();
        int score = game.getScore();

        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be zero.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move left must change the board.");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int expectedScore = 4;

        assertArrayEquals(expectedBoard, game.getBoard(), "Board after moving left is incorrect.");
        assertEquals(expectedScore, game.getScore(), "Score after moving left is incorrect.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move left must not change the board.");

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int expectedScore = 0;

        assertArrayEquals(expectedBoard, game.getBoard(), "Board after moving left must remain unchanged.");
        assertEquals(expectedScore, game.getScore(), "Score after moving left must remain unchanged.");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false);

        assertTrue(game.isWon(), "Game must detect winning state with a 2048 tile.");
    }
}