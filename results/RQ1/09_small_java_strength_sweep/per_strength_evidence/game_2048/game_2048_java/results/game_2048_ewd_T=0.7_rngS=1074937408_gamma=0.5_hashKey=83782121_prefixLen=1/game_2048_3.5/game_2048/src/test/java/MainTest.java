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
        Main.Game testGame = new Main.Game();
        int[][] board = testGame.getBoard();
        assertEquals(2, countNonZeroTiles(board), "Board should have exactly two non-zero tiles");
        assertEquals(0, testGame.getScore(), "Initial score should be zero");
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
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match after one merge");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to one merge");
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
        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board");
        assertArrayEquals(boardFixture, game.getBoard(), "Board state should remain the same");
        assertEquals(0, game.getScore(), "Score should remain the same due to no-op");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardFixture, false);
        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board");
    }

    private int countNonZeroTiles(int[][] board) {
        return (int) Arrays.stream(board)
                         .flatMapToInt(Arrays::stream)
                         .filter(tile -> tile > 0)
                         .count();
    }

    private void assertArrayEquals(int[][] expected, int[][] actual, String message) {
        assertEquals(expected.length, actual.length, message + ": Number of rows differ");
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], message + ": Row " + i + " differs");
        }
    }
}