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
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int score = game.getScore();

        assertArrayEquals(expectedBoard, game.getBoard(), "Move LEFT should result in [4, 2, 0, 0] row.");
        assertEquals(4, score, "Score should increase by 4 after moving LEFT.");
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
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int score = game.getScore();

        assertArrayEquals(expectedBoard, game.getBoard(), "Move LEFT should be a no-op.");
        assertEquals(0, score, "Score should remain unchanged after a no-op move.");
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

        assertTrue(game.isWon(), "With a 2048 tile, isWon() should return true.");
    }
}