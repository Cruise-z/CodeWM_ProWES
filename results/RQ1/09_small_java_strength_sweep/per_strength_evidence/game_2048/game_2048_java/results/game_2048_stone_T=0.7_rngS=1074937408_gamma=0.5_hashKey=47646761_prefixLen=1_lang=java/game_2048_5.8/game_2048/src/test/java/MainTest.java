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
        int[][] initialBoard = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : initialBoard) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(0, game.getScore(), "Score is initially 0");
        assertEquals(2, nonZeroTileCount, "Board has exactly 2 non-zero tiles");
        assertFalse(game.isWon(), "Not yet won");
        assertFalse(game.isLost(), "Not yet lost after initial setup");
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
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [4, 2, 0, 0] in the first row");
        assertEquals(4, game.getScore(), "Score increases by 4");
        assertFalse(game.isWon(), "Not yet won");
        assertFalse(game.isLost(), "Not yet lost after first row merge");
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

        boolean changed = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertFalse(changed, "Board should be unchanged");
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [2, 0, 0, 0] in the first row");
        assertEquals(0, game.getScore(), "Score remains 0");
        assertFalse(game.isWon(), "Not yet won");
        assertFalse(game.isLost(), "Not yet lost after no-op");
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

        boolean gameWon = game.isWon();

        assertTrue(gameWon, "Win detected when 2048 is present on the board");
        assertEquals(0, game.getScore(), "Score remains 0 after setting board");
        assertFalse(game.isLost(), "Not yet lost after setting winning state without moves");
    }
}