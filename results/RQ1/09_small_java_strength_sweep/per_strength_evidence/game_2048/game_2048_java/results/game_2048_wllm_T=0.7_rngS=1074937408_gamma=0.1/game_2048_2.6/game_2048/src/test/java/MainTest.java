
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
        // Test that constructing a Game has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTiles = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "Score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Test that moving LEFT merges tiles correctly and updates score accordingly, with spawn disabled
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board.");
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(expectedBoardAfterMove, boardAfterMove, "Board should match expected state after move LEFT.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the single merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Test that a no-op move does not change the board or score, and no tile spawns
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should not change the board.");
        int[][] expectedBoardAfterMove = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(expectedBoardAfterMove, boardAfterMove, "Board should remain unchanged after no-op move LEFT.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move LEFT.");
    }

    @Test
    public void testWinDetection() {
        // Test that isWon() returns true when a 2048 tile is present, with spawn disabled
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon(), "isWon() should return true when a 2048 tile is present.");
    }
}