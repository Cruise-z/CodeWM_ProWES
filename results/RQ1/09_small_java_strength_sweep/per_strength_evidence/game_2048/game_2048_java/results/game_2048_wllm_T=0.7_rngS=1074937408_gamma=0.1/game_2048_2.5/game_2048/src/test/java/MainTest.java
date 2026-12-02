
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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a single merge is possible
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn

        // Move left, which should result in a single merge and no additional spawn
        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board");
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should match expected state after move");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where no merge is possible
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn

        // Move left, which should result in no change to the board and no spawn
        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board");
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a winning tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn

        // Check if the game is won
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}