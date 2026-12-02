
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
        int score = game.getScore();

        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture row [2,2,2,0] and disable spawn
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT
        boolean moveResult = game.move(Main.Direction.LEFT);

        // Verify the board state and score
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertTrue(moveResult, "Move LEFT should result in a change.");
        assertArrayEquals(expectedBoard, actualBoard, "Board should match expected state after move LEFT.");
        assertEquals(4, score, "Score should increase by 4 after merging tiles.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture row [2,0,0,0] and enable spawn
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT
        boolean moveResult = game.move(Main.Direction.LEFT);

        // Verify the board state and score
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertFalse(moveResult, "Move LEFT should be a no-op.");
        assertArrayEquals(expectedBoard, actualBoard, "Board should remain unchanged after no-op move LEFT.");
        assertEquals(0, score, "Score should remain unchanged after no-op move LEFT.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a 2048 tile and disable spawn
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check win condition
        boolean isWon = game.isWon();

        assertTrue(isWon, "Game should be won with a 2048 tile present.");
    }
}