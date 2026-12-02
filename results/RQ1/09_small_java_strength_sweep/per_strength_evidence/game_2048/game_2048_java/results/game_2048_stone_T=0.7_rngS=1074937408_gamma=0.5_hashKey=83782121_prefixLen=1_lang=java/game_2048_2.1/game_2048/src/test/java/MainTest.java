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
        // Main.main(String[] args) is a thin, headless entrypoint, so we directly check the state of the created Game object.
        assertTrue(game.getScore() == 0, "Initial score should be 0.");
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn for this test to focus on the merge logic
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board.");
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after LEFT move is incorrect.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after LEFT merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn for this test but ensure the move is a no-op
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board.");
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should remain unchanged after no-op LEFT move.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op LEFT move.");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn for this test to focus on win condition
        game.setBoardFixture(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        }, false);

        assertTrue(game.isWon(), "Game should be won if a tile with value 2048 is present.");
    }
}