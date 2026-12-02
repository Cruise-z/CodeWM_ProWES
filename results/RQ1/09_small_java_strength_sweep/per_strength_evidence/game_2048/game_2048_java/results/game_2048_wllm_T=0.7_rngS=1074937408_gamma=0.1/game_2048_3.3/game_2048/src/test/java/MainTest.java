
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
        // Verify that the game has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a specific board state
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // Disable spawn after move

        // Move left, which should result in a merge and score update
        boolean moveResult = game.move(Main.Direction.LEFT);

        assertTrue(moveResult);
        board = game.getBoard();

        // Verify the expected board state and score
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, board);
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture with a specific board state that is a no-op for left move
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, true); // Enable spawn after move

        // Move left, which should result in no change to the board and score
        boolean moveResult = game.move(Main.Direction.LEFT);

        assertFalse(moveResult);
        board = game.getBoard();

        // Verify the expected board state and score
        assertArrayEquals(fixtureBoard, board);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // Disable spawn after move

        // Verify that the game is won
        assertTrue(game.isWon());
    }
}