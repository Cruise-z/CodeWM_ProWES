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
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match after move LEFT");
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
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op");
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
        assertTrue(game.isWon(), "Game should be won with 2048 tile");
    }

    private static int countNonZeroTiles(int[][] board) {
        return (int) Arrays.stream(board)
                         .flatMapToInt(Arrays::stream)
                         .filter(tile -> tile != 0)
                         .count();
    }

    private static void assertArrayEquals(int[][] expected, int[][] actual, String message) {
        assertEquals(Arrays.deepToString(expected), Arrays.deepToString(actual), message);
    }
}