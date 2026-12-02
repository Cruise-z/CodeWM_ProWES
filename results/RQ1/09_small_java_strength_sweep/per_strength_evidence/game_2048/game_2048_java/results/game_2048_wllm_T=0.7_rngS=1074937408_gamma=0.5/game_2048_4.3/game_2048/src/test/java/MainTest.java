
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // Testing A01, A02, A04, A05
        Main.Game game = new Main.Game();

        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        // No reliance on their coordinates or values beyond invariants.
        assertEquals(game.getScore(), 0);
        int[][] board = game.getBoard();
        assertEquals(countNonZeroTiles(board), 2);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Testing A02, A10, A08, A04, A05
        Main.Game game = new Main.Game();

        // Set fixture row to [2,2,2,0] and spawn disabled
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Enable no spawn and load board
        game.setBoardFixture(fixtureBoard, false);

        // Move Left
        assertTrue(game.move(Main.Direction.LEFT));
        assertEquals(game.getScore(), 4);

        // Check resulting state
        board = game.getBoard();
        assertEquals(countValue(board, 4), 1);
        assertEquals(countValue(board, 2), 1);
        assertEquals(countValue(board, 0), 12);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Testing A02, A10, A08, A04, A05
        Main.Game game = new Main.Game();

        // Set fixture row to [2,0,0,0] and spawn enabled
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Enable no spawn and load board
        game.setBoardFixture(fixtureBoard, true);

        // Move Left
        assertFalse(game.move(Main.Direction.LEFT));
        assertEquals(game.getScore(), 0);

        // Check resulting state is the same, hence it was a no-op
        board = game.getBoard();
        assertEquals(countValue(board, 2), 1);
        assertEquals(countValue(board, 0), 15);
    }

    @Test
    public void testWinDetection() {
        // Testing A02, A10, A06
        Main.Game game = new Main.Game();

        // Fix board so we win (one tile at least 2048)
        int[][] fixtureBoard = {
                {1024, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}};

        // Enable no spawn and load board
        game.setBoardFixture(fixtureBoard, false);

        // Check that isWon is true.
        assertTrue(game.isWon());
    }


    // Helper method: Counts non-zero elements in a matrix
    private int countNonZeroTiles(int[][] matrix) {
        int count = 0;
        for (int[] row : matrix) {
            for (int element : row) {
                if (element != 0) {
                    count++;
                }
            }
        }
        return count;
    }


    // Helper method: Counts how many times a certain element appears in a matrix
    private int countValue(int[][] matrix, int element) {
        int count = 0;
        for (int[] row : matrix) {
            for (int e : row) {
                if (e == element) {
                    count++;
                }
            }
        }
        return count;
    }
}