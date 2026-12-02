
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
        // Main.main does not affect any static state that can be asserted here, so we focus on Game
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Board should have exactly two non-zero tiles after initialization");
        assertEquals(0, game.getScore(), "Score should be 0 after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a known board state
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "Move should have changed the board");

        // Verify board state and score
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after moving left");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a known board state
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "Move should not have changed the board");

        // Verify board state and score remain unchanged
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a known board state that includes a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check win condition
        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board");
    }
}