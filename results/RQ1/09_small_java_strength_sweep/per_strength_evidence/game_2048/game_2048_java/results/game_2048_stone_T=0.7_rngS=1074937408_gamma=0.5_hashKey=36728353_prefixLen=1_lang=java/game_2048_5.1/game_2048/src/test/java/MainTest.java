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
        int[][] board = game.getBoard();
        int score = game.getScore();

        int numberOfTiles = 0;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] != 0) {
                    numberOfTiles++;
                }
            }
        }

        assertEquals(2, numberOfTiles, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "Move left should change the board.");
        assertEquals(4, scoreAfterMove, "Score should be 4 after moving left.");

        int numberOfTilesAfterMerge = 0;
        for (int row = 0; row < boardAfterMove.length; row++) {
            for (int col = 0; col < boardAfterMove[row].length; col++) {
                if (boardAfterMove[row][col] != 0) {
                    numberOfTilesAfterMerge++;
                }
            }
        }

        assertEquals(2, numberOfTilesAfterMerge, "Should only have two tiles after merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "Move left should be a no-op and not change the board.");
        assertEquals(0, scoreAfterMove, "Score should remain 0 as no merge occurs.');

        int numberOfTilesAfterNoOp = 0;
        for (int row = 0; row < boardAfterMove.length; row++) {
            for (int col = 0; col < boardAfterMove[row].length; col++) {
                if (boardAfterMove[row][col] != 0) {
                    numberOfTilesAfterNoOp++;
                }
            }
        }

        assertEquals(1, numberOfTilesAfterNoOp, "Should still have only one tile after the no-op move.");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        boolean isWon = game.isWon();

        assertTrue(isWon, "Should report game is won as there is a tile with value 2048 on the board.");
    }
}