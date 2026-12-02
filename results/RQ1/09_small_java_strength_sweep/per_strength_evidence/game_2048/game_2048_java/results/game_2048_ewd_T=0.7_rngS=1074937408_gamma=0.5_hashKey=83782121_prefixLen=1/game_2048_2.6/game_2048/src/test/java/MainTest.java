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
        // Set up a fixture where merging is possible but only one merge happens
        int[][] board = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false); // Disable spawn to focus on the merge logic

        assertTrue(game.move(Main.Direction.LEFT), "Moving left should change the board.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(4, game.getScore(), "Score should increase by 4 due to one merge.");
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match the expected state after one merge.");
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
        game.setBoardFixture(board, true); // Spawn is enabled but should not occur

        assertFalse(game.move(Main.Direction.LEFT), "Moving left should not change the board.");
        assertEquals(0, game.getScore(), "Score should remain 0.");
        assertArrayEquals(board, game.getBoard(), "Board state should remain unchanged.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning condition
        int[][] board = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false); // Disable spawn to focus on win detection

        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board.");
        assertFalse(game.isLost(), "Game should not be lost when a win condition is present.");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length, "Number of rows mismatch.");
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], "Row " + i + " mismatch.");
        }
    }
}