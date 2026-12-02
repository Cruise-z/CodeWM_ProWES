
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
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture row [2,2,2,0] and disable spawn.
        int[][] fixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move left and check the expected result.
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int expectedScore = 4;

        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(expectedBoard, boardAfterMove, "The board after moving left should be [4,2,0,0]");
        assertEquals(expectedScore, scoreAfterMove, "The score after moving left should be 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture row [2,0,0,0] and enable spawn.
        int[][] fixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move left and check the expected result.
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int expectedScore = 0;

        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(expectedBoard, boardAfterMove, "The board should remain unchanged after a no-op move.");
        assertEquals(expectedScore, scoreAfterMove, "The score should remain unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set up a board containing a 2048 tile and disable spawn.
        int[][] fixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check if the game is won.
        boolean isWon = game.isWon();

        assertTrue(isWon, "The game should be won if there is a 2048 tile on the board.");
    }
}