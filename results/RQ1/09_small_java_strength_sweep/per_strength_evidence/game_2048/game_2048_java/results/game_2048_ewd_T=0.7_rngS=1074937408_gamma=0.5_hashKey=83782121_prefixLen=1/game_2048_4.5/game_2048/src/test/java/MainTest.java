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
        game.setBoardFixture(boardFixture, false); // Disable spawn for testing
        assertTrue(game.move(Main.Direction.LEFT), "Left move should change the board");
        assertEquals(3, countNonZeroTiles(game.getBoard()), "After merging, there should be exactly three tiles");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true); // Spawn is enabled
        assertFalse(game.move(Main.Direction.LEFT), "Left move is a no-op");
        assertEquals(countNonZeroTiles(boardFixture), countNonZeroTiles(game.getBoard()), "Board should remain unchanged");
        assertEquals(0, game.getScore(), "No-op move does not affect score");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardFixture, false); // Disable spawn for testing
        assertTrue(game.isWon(), "Game should detect a win with 2048 tile");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int i = 0; i < Main.Game.BOARD_SIZE; ++i) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; ++j) {
                if (board[i][j] > 0) {
                    count++;
                }
            }
        }
        return count;
    }
}