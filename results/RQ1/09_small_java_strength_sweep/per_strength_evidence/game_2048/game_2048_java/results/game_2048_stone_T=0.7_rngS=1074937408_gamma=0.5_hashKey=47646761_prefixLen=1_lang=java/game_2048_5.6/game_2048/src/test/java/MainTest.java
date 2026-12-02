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
        assertEquals(0, game.getScore(), "Score should be 0 initially");
        assertEquals(2, nonZeroTileCount, "Board should have exactly 2 non-zero tiles");
        assertFalse(game.isWon(), "Game should not be won initially");
        assertFalse(game.isLost(), "Game should not be lost initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] testBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testBoard, false);

        boolean boardChanged = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [4, 2, 0, 0] in the row");
        assertEquals(4, game.getScore(), "Score should be 4 after merge");
        assertTrue(boardChanged, "Board should have changed");
        assertFalse(game.isWon(), "Game should not be won");
        assertFalse(game.isLost(), "Game should not be lost initially");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] testBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testBoard, true);

        boolean boardChanged = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be unchanged");
        assertEquals(0, game.getScore(), "Score should be 0 after no-op");
        assertFalse(boardChanged, "Board should have no changes");
        assertFalse(game.isWon(), "Game should not be won");
        assertFalse(game.isLost(), "Game should not be lost initially");
    }

    @Test
    public void testWinDetection() {
        int[][] testBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testBoard, false);

        boolean boardChanged = game.isWon();

        int[][] expectedBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be unchanged");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(boardChanged, "Board should have no changes");
        assertTrue(game.isWon(), "Game should be won");
        assertFalse(game.isLost(), "Game should not be lost initially");
    }
}