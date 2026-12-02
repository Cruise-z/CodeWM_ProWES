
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
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;

        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(0, game.getScore(), "Score should be 0 initially");
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertFalse(game.isWon(), "Game should not be won initially");
        assertFalse(game.isLost(), "Game should not be lost initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] initialBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be compressed and merged correctly");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merge");
        assertFalse(game.isWon(), "Game should not be won");
        assertFalse(game.isLost(), "Game should not be lost");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] initialBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertFalse(boardChanged, "Board should not change for a no-op move");
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged");
        assertEquals(0, game.getScore(), "Score should remain unchanged");
        assertFalse(game.isWon(), "Game should not be won");
        assertFalse(game.isLost(), "Game should not be lost");
    }

    @Test
    public void testWinDetection() {
        int[][] initialBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        assertTrue(game.isWon(), "Game should be won when there is a 2048 tile");
        assertFalse(game.isLost(), "Game should not be lost");
    }
}