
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
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not leave any persistent static state, so we focus on Game initialization
        int[][] board = game.getBoard();
        assertEquals(0, game.getScore(), "Initial score should be 0");

        // Verify that there are exactly two non-zero tiles on the board
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "There should be exactly two non-zero tiles on the board after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture where a single merge is expected
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left, which should result in a single merge
        assertTrue(game.move(Main.Direction.LEFT), "Move should return true if the board changed");

        // Verify the expected board state after the move
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after merging");

        // Verify the score increased correctly
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles of value 2");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture where no move is expected
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left, which should be a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Move should return false if no tiles were moved");

        // Verify the board state remains unchanged
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged for a no-op move");

        // Verify the score did not change
        assertEquals(0, game.getScore(), "Score should remain unchanged for a no-op move");

        // Verify no tile was spawned
        assertFalse(containsTileValue(game.getBoard(), 2), "No new tile should be spawned during a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a fixture with a 2048 tile
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won
        assertTrue(game.isWon(), "The game should be in a won state with a 2048 tile");
    }

    private boolean containsTileValue(int[][] board, int value) {
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == value) {
                    return true;
                }
            }
        }
        return false;
    }
}