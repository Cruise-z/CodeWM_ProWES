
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

        // Main.main does not modify the game state directly, so we check the initial state of a new Game instance.
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Check that the score is initially 0.
        assertEquals(0, score, "Initial score should be 0");

        // Check that there are exactly two non-zero tiles on the board.
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles in the initial board state");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a fixture with a single row of tiles [2, 2, 2, 0] and disable post-move spawn.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left.
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "The move should have been successful");

        // Verify the resulting board state.
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "The board state after moving left should match the expected state");

        // Verify that the score has increased by 4 (the value of the merged tile).
        assertEquals(4, game.getScore(), "The score should have increased by 4 after merging two tiles of value 2");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a fixture with a single row of tiles [2, 0, 0, 0] and enable post-move spawn.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left.
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "The move should have been a no-op");

        // Verify that the board state remains unchanged.
        assertArrayEquals(fixtureBoard, game.getBoard(), "The board state should remain unchanged after a no-op move");

        // Verify that the score remains 0.
        assertEquals(0, game.getScore(), "The score should remain 0 after a no-op move");

        // Verify that no new tile was spawned.
        assertEquals(1, countNonZeroTiles(game.getBoard()), "Only the initial tile should remain after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set up a fixture with a board containing a 2048 tile and disable post-move spawn.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check that the game is won.
        assertTrue(game.isWon(), "The game should be won if there is a 2048 tile on the board");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}