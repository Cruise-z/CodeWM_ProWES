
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
        // Test that the board has exactly two non-zero tiles after initializing a Game
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Board should have exactly two non-zero tiles after initialization.");
        
        // Test that the score is 0 after initializing a Game
        assertEquals(0, game.getScore(), "Score should be 0 after initialization.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a board fixture with a single row having [2, 2, 2, 0]
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT and verify the board and score
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "The move should change the board.");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "The board should be [4, 2, 0, 0] after moving LEFT.");

        assertEquals(4, game.getScore(), "The score should increase by 4 after merging two 2's into a 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a board fixture with a single row having [2, 0, 0, 0]
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT and verify that the board and score do not change
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "The move should be a no-op.");

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "The board should remain unchanged after a no-op LEFT move.");

        assertEquals(0, game.getScore(), "The score should remain unchanged after a no-op LEFT move.");
    }

    @Test
    public void testWinDetection() {
        // Set a board fixture with a single tile having value 2048
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Verify that the game is won
        assertTrue(game.isWon(), "The game should be won when there is a 2048 tile on the board.");
    }
}