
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
        // Verify that the game has exactly two non-zero tiles and score is 0 after construction
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a single merge is possible with spawn disabled
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertTrue(moveMade, "Move LEFT should result in a change to the board.");

        // Verify the expected board state and score
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "The board state after moving LEFT does not match the expected state.");
        assertEquals(4, game.getScore(), "The score after moving LEFT should increase by the value of the merged tiles.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where no move should change the board
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertFalse(moveMade, "Move LEFT should not result in a change to the board.");

        // Verify the expected board state and score
        assertArrayEquals(fixtureBoard, game.getBoard(), "The board state after moving LEFT should remain unchanged.");
        assertEquals(0, game.getScore(), "The score after moving LEFT should remain unchanged.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture where a win condition is met
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Verify win condition
        assertTrue(game.isWon(), "A tile with value 2048 should result in a win condition.");
    }
}