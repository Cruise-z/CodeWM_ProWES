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

        // Move left and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "The move should have changed the board.");
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0], "The first row should be [4, 2, 0, 0] after moving left.");
        assertEquals(4, scoreAfterMove, "The score should increase by 4 after merging.");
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

        // Move left and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "The move should be a no-op.");
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardAfterMove[0], "The first row should remain [2, 0, 0, 0] after moving left.");
        assertEquals(0, scoreAfterMove, "The score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set up a board with a 2048 tile and disable spawn.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check if the game is won.
        boolean won = game.isWon();

        assertTrue(won, "The game should be won with a 2048 tile present.");
    }
}