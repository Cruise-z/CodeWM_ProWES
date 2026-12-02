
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
        // A01, A02, A04, A05
        assertEquals(0, game.getScore(), "Initial score should be 0");
        int[][] board = game.getBoard();
        int nonZeroCells = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCells++;
                }
            }
        }
        assertEquals(2, nonZeroCells, "There should be exactly two non-zero tiles on the board after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // spawn disable to ensure no additional spawning
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should succeed and change the board state");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "After move LEFT, board state should match expected output");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles of value 2 into one tile of value 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // spawn enabled
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op and leave the board unchanged");
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after a no-op move");
        assertEquals(0, game.getScore(), "Score should remain zero after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        int[][] fixtureBoard = {
            {1024, 256, 64, 2},
            {512, 128, 32, 4},
            {256, 64, 0, 0},
            {0, 0, 0, 2048} // Winning condition
        };
        game.setBoardFixture(fixtureBoard, false); // spawn disable to ensure no additional spawning
        assertTrue(game.isWon(), "The game should be in a won state with a 2048 tile");
    }
}