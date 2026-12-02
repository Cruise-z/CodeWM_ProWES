
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01: public static void main(String[] args)
        // A02: public Game()
        // A04: public int[][] getBoard()
        // A05: public int getScore()

        Main.Game game = new Main.Game();

        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        // No reliance on their coordinates or values beyond invariants.
        int[][] board = game.getBoard();
        assertEquals(2, countNonZeroTiles(board));
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02: public Game()
        // A10: public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08: public boolean move(Main.Direction dir)
        // A04: public int[][] getBoard()
        // A05: public int getScore()

        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // With fixture row [2,2,2,0] and spawn disabled, move LEFT
        // results in row [4,2,0,0] and score increases by 4. No additional spawn occurs.
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertEquals(4, boardAfterMove[0][0]);
        assertEquals(2, boardAfterMove[0][1]);
        assertEquals(0, boardAfterMove[0][2]);
        assertEquals(0, boardAfterMove[0][3]);
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02: public Game()
        // A10: public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08: public boolean move(Main.Direction dir)
        // A04: public int[][] getBoard()
        // A05: public int getScore()

        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // With fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op:
        // board unchanged and score unchanged (0). No tile spawns on a no-op.
        game.setBoardFixture(fixtureBoard, true);

        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertEquals(2, boardAfterMove[0][0]);
        assertEquals(0, boardAfterMove[0][1]);
        assertEquals(0, boardAfterMove[0][2]);
        assertEquals(0, boardAfterMove[0][3]);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // A02: public Game()
        // A10: public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06: public boolean isWon()

        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {1024, 256, 64, 4},
            {512, 2048, 64, 4},
            {128, 64, 0, 0},
            {16, 0, 0, 0}
        };

        // With a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically.
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon());
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}