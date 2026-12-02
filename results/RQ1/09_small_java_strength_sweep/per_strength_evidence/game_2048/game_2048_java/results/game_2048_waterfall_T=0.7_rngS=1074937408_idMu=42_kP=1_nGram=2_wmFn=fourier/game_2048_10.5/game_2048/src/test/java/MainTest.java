import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main() initializes a Game object with exactly two non-zero tiles and score is 0.
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Score should be 0 after initialization");
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a move in a given direction performs a single merge and updates the score accordingly.
        Main.Game game = new Main.Game();
        // Setting a deterministic board fixture to [2,2,2,0]
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        // Move left
        assertTrue(game.move(Main.Direction.LEFT), "Board should change after moving left");
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoardAfterMove, game.getBoard()), "Board state should match expected state after moving left");
        assertEquals(4, game.getScore(), "Score should increase by 4 after moving left");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        Main.Game game = new Main.Game();
        // Setting a deterministic board fixture to [2,0,0,0]
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        // Move left
        assertFalse(game.move(Main.Direction.LEFT), "Board should not change after moving left");
        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()), "Board state should remain unchanged after moving left");
        assertEquals(0, game.getScore(), "Score should remain unchanged after moving left");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection works correctly when a 2048 tile is present on the board.
        Main.Game game = new Main.Game();
        // Setting a deterministic board fixture to contain a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board");
    }
}