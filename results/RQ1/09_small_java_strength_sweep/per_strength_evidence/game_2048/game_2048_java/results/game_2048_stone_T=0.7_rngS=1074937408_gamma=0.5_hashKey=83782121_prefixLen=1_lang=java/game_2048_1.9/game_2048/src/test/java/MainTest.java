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
        // Main.main(String[] args) is a thin, headless entrypoint, so we directly check the state of the game object.
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0");

        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // Disable spawn
        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after move LEFT should match expected state");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two 2s into a 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, true); // Enable spawn
        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board");
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board state should remain unchanged after no-op move LEFT");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };

        game.setBoardFixture(fixtureBoard, false); // Disable spawn
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}