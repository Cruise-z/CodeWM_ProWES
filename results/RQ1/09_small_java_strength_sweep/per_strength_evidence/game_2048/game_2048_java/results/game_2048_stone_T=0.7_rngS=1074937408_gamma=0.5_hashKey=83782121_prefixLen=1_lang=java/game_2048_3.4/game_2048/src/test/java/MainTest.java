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
        // Main.main(new String[]{}); // Uncomment if needed, though not directly testable here
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(2, countNonZeroTiles(board), "Board should have exactly two non-zero tiles");
        assertEquals(0, score, "Initial score should be 0");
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
        
        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match the expected state");
        assertEquals(4, game.getScore(), "Score should increase by 4");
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

        assertFalse(game.move(Main.Direction.LEFT), "No-op move should not change the board");
        assertArrayEquals(boardFixture, game.getBoard(), "Board state should remain the same");
        assertEquals(0, game.getScore(), "Score should remain 0");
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

        assertTrue(game.isWon(), "Game should detect win condition");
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

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length, "Number of rows must match");
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], "Row " + i + " should match");
        }
    }
}