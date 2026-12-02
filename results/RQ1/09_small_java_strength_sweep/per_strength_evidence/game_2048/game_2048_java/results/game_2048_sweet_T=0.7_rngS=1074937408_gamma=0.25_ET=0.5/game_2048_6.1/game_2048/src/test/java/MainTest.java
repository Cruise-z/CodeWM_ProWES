
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Main.main does not change game state directly; just creating a Game
        Main.main(new String[]{});
        assertFalse(anyTileIs2048(game.getBoard()), "No tile should be 2048 initially.");
        assertFalse(anyTileIs2048(game.getBoard()), "No tile should be 2048 initially.");
        assertEquals(2, countNonZeroTiles(game.getBoard()), "There should be exactly two non-zero tiles after initialization.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where one move (LEFT) should result in a single merge and incremented score correctly
        // without any tile spawning as a subsequent move
        int[][] boardState = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // spawn enabled=false as a no_spawn test.

        // Execute a LEFT move
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertTrue(moveMade, "Move LEFT should have modified the board.");

        // Verify board state: row[0] -> [4, 2, 0, 0]
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Row should have compressed with one merge and increment to 4 and leave remaining 2 intact");
        assertEquals(4, game.getScore(), "Move LEFT resulted in a merge adding 4 to overall score without any double-matching tile.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where one move (LEFT) should result in a no-op, hence
        // no spawning should occur regardless of the board state before move
        int[][] boardState = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // spawn enabled=true, yet it should have no impact

        // Execute a LEFT move
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertFalse(moveMade, "Move LEFT did not change the board state (no adjacent elements to merge)");
        // Verify board state: row[0] -> [2, 0, 0, 0]: unchanged
        // Verify no spawning despite spawn enabled
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Row should remain completely the same after no-op left-move despite spawn enabled");
        assertEquals(0, game.getScore(), "No op left-move does not increase the overall score either.");
    }

    @Test
    public void testWinDetection() {
        // Setup a board where one move (e.g., RIGHT) should result in a 2048 tile
        // ensuring isWon returns true post such a state (after move and win-check).
        int[][] boardState = {
            {1024, 512, 256, 256},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // spawn enabled=false as a no_spawn test.

        // Execute a RIGHT move
        boolean moveMade = game.move(Main.Direction.RIGHT);
        assertTrue(moveMade, "Move RIGHT merges two tiles resulting in a board change.");
        // Verify board state: row[0] -> [0, 0, 1024, 512]: unchanged
        // Verify no spawning despite spawn enabled
        int[][] expectedBoard = {
            {0, 0, 1024, 1024}, // 256 merges to 512, which itself merges to 1024; but the rightmost tile 1024 stays due to only one merger-per-tile
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Row should have two merged elements after no-op left-move despite spawn enabled");
        // Verify 2048 win-detection condition
        assertFalse(game.isWon(), "isWon should detect 2048 presence and hence be True");

        // Prepare new state that contains 2048
        boardState = new int[][]{
            {1024, 512, 256, 256},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardState, false); // spawn enabled=false as a no_spawn test.

        // Verify 2048 win-detection condition
        assertTrue(game.isWon(), "isWon should detect 2048 presence and hence be True");
    }

    /* Private Helpers Methods - These methods help reduce duplication within the tests, enhancing maintainability and reusability of the test-cases */
    private boolean anyTileIs2048(int[][] board) {
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] == 2048) {
                    return true;
                }
            }
        }
        return false;
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}