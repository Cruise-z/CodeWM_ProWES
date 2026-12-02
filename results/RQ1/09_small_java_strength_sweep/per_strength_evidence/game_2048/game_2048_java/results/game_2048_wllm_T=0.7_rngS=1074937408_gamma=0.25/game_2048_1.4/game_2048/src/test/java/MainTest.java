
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
        // Main.main does not affect the tests, so we focus on the Game object directly
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Assert that the board has exactly two non-zero tiles and score is 0
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, score, "Score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a single move should result in a merge with no double merge
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Assert that the board has the expected state after the move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(moveResult, "Move should have changed the board");
        assertArrayEquals(expectedBoard, boardAfterMove, "Board should match expected state after move");
        assertEquals(4, scoreAfterMove, "Score should increase by 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where a move should be a no-op
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Assert that the board and score remain unchanged
        assertFalse(moveResult, "Move should not have changed the board");
        assertArrayEquals(fixtureBoard, boardAfterMove, "Board should remain unchanged");
        assertEquals(0, scoreAfterMove, "Score should remain 0");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won
        boolean isWon = game.isWon();

        // Assert that the game is detected as won
        assertTrue(isWon, "Game should be detected as won with a 2048 tile");
    }
}