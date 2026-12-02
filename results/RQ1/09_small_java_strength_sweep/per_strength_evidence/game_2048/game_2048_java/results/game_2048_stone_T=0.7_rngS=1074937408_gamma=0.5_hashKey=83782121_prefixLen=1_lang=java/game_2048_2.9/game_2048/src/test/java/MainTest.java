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
        // Main.main(String[] args) is a thin, headless entrypoint, so we directly check Game initialization
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0.");
        assertEquals(2, countNonZeroTiles(board), "Initial board should have exactly two non-zero tiles.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture where merging is possible but double merging is not
        int[][] board = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false); // Disable spawn

        assertTrue(game.move(Main.Direction.LEFT), "Moving left should change the board.");
        assertArrayEquals(new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, game.getBoard(), "Board state should match after moving left with a single merge.");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to one merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture where no move is possible
        int[][] board = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, true); // Enable spawn

        assertFalse(game.move(Main.Direction.LEFT), "Moving left should not change the board.");
        assertArrayEquals(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, game.getBoard(), "Board state should remain the same after a no-op move.");
        assertEquals(0, game.getScore(), "Score should remain unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning tile
        int[][] board = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false); // Disable spawn

        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board.");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}