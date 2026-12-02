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
        // Test if board has exactly two non-zero tiles after creating a Game
        int nonZeroTileCount = 0;
        int[][] board = game.getBoard();
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles after creation.");

        // Test if initial score is 0
        assertEquals(0, game.getScore(), "Score should be 0 after creation.");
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

        boolean changed = game.move(Main.Direction.LEFT);

        int expectedBoard1[][];
        int expectedBoard2[][] = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertEquals(true, changed, "Board should have changed.");
        
        int expectedBoard3[][] = game.getBoard();
        assertArrayEquals(expectedBoard2, expectedBoard3, "Board should be [4, 2, 0, 0] in the first row, remaining rows should be zeros.");
        
        assertEquals(4, game.getScore(), "Score should increase by 4 after merge.");

        boolean changed2 = game.move(Main.Direction.LEFT);
        assertEquals(false, changed2, "Board should NOT change after no-op move.");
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

        assertFalse(changed, "Board should NOT change after no-op move.");

        int expectedBoard[][];
        int expectedBoard2[][] = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int expectedBoard3[][] = game.getBoard();
        assertArrayEquals(expectedBoard2, expectedBoard3, "Board should be [2, 0, 0, 0] in the first row, remaining rows should be zeros.");

        assertEquals(0, game.getScore(), "Score should NOT change after no-op move.");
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

        boolean won = game.isWon();

        assertTrue(won, "isWon method should return true after placing a 2048 tile on the board.");
    }
}