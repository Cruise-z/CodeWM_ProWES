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
        int nonZeroTileCount = 0;
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (board[i][j] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "After creating a Game, board should have exactly two non-zero tiles");
        assertEquals(0, testGame.getScore(), "After creating a Game, score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawn
        assertTrue(game.move(Main.Direction.LEFT));

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(compareBoards(expectedBoard, game.getBoard()));
        assertEquals(4, game.getScore(), "After merging, score should increase by 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, true); // Spawn should not happen
        assertFalse(game.move(Main.Direction.LEFT));

        assertTrue(compareBoards(boardFixture, game.getBoard()));
        assertEquals(0, game.getScore(), "No-op move, board and score should remain the same");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawn
        assertTrue(game.isWon());
    }

    private boolean compareBoards(int[][] expected, int[][] actual) {
        if (expected.length != actual.length) {
            return false;
        }
        for (int i = 0; i < expected.length; ++i) {
            if (!Arrays.equals(expected[i], actual[i])) {
                return false;
            }
        }
        return true;
    }
}