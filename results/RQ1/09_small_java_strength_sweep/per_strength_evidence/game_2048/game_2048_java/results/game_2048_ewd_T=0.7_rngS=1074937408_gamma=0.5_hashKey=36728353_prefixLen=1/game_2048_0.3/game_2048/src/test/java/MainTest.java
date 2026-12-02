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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        int score = game.getScore();

        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup fixture with row [2, 2, 2, 0] and disable spawn.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and check the result.
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(expectedBoard, boardAfterMove, "Board should be [4, 2, 0, 0] after moving left.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after the move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup fixture with row [2, 0, 0, 0] and enable spawn.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left and check the result.
        game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(fixtureBoard, boardAfterMove, "Board should remain [2, 0, 0, 0] after moving left.");
        assertEquals(0, scoreAfterMove, "Score should remain 0 after the no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Setup fixture with a board containing a 2048 tile and disable spawn.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won.
        boolean isWon = game.isWon();

        assertTrue(isWon, "Game should be won if a 2048 tile is present.");
    }
}