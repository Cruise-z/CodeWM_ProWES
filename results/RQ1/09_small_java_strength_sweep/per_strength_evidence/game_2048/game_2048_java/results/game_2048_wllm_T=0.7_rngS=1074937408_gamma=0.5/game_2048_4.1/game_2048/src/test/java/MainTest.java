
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
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT
        assertTrue(game.move(Main.Direction.LEFT));
        assertEquals(game.getScore(), 4);

        // Expected board after LEFT move: [4, 2, 0, 0]
        board = game.getBoard();
        assertEquals(board[0][0], 4);
        assertEquals(board[0][1], 2);
        assertEquals(board[0][2], 0);
        assertEquals(board[0][3], 0);
        assertEquals(countNonZeroTiles(board), 2);

        // No additional spawn occurs
        assertEquals(game.getScore(), 4); // Score unchanged since no spawn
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
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT
        assertFalse(game.move(Main.Direction.LEFT));
        assertEquals(game.getScore(), 0);

        // Expected board after LEFT move: [2, 0, 0, 0]
        board = game.getBoard();
        assertEquals(board[0][0], 2);
        assertEquals(board[0][1], 0);
        assertEquals(board[0][2], 0);
        assertEquals(board[0][3], 0);
        assertEquals(countNonZeroTiles(board), 1);

        // No tile spawns on a no-op
        assertEquals(game.getScore(), 0);
    }

    @Test
    public void testWinDetection() {
        // Testing A02, A10, A06
        Main.Game game = new Main.Game();

        // Set fixture row to contain a 2048 tile
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check for win condition
        assertTrue(game.isWon());
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int num : row) {
                if (num != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}