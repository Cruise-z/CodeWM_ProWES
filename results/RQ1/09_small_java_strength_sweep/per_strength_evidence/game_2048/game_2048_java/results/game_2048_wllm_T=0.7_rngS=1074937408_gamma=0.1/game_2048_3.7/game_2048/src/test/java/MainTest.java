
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
        assertNotNull(game);
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles initially.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] expectedBoardAfterMove = new int[][]{
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Move LEFT did not result in expected board state.");
        assertEquals(4, game.getScore(), "Score after a merge should increase by the value of the merged tile.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic testing
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] expectedBoardAfterNoOp = new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterNoOp, game.getBoard(), "Move LEFT did not result in a no-op, which it should.");
        assertEquals(0, game.getScore(), "Score after a no-op should remain unchanged.");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing
        assertTrue(game.isWon());
        assertFalse(game.isLost(), "A game with a 2048 tile is won, hence it should not be lost.");
    }
}