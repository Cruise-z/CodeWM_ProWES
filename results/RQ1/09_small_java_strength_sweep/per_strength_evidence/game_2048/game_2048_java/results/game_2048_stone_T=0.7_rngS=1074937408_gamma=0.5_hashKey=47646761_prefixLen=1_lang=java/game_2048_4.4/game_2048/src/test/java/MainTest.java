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
        assertEquals(0, game.getScore(), "Initial score should be 0.");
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

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "After move LEFT on row [2,2,2,0], the board should be [4,2,0,0].");

        assertEquals(4, game.getScore(), "Score after move LEFT with row [2,2,2,0] should be 4.");
        
        assertFalse(changed, "A subsequent identical move LEFT should be a no-op since the board has already merged once.");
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

        assertArrayEquals(expectedBoard, game.getBoard(), "After move LEFT on row [2,0,0,0], the board should remain [2,0,0,0].");

        assertEquals(0, game.getScore(), "Score after move LEFT with row [2,0,0,0] should be 0.");

        assertFalse(changed, "A no-op move LEFT with row [2,0,0,0] should return false indicating no changes.");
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

        assertTrue(gameWon, "With a board containing a 2048 tile and spawn disabled, isWon() should return true.");
    }
}