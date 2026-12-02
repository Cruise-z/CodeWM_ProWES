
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
        // Test that the board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;

        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Score should be 0 initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a specific board and disable spawn.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT and check the board and score.
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(moveResult, "The move should have changed the board");
        assertArrayEquals(expectedBoard, game.getBoard(), "The board should have been updated correctly after the move");
        assertEquals(4, game.getScore(), "The score should have increased by 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a specific board and enable spawn.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT which should be a no-op.
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertFalse(moveResult, "The move should not have changed the board");
        assertArrayEquals(expectedBoard, game.getBoard(), "The board should remain unchanged after the no-op move");
        assertEquals(0, game.getScore(), "The score should remain unchanged");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a specific board that includes a 2048 tile and disable spawn.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Test that the game is won.
        assertTrue(game.isWon(), "The game should be won when a 2048 tile is present");
        assertFalse(game.isLost(), "The game should not be lost when a 2048 tile is present");
    }
}