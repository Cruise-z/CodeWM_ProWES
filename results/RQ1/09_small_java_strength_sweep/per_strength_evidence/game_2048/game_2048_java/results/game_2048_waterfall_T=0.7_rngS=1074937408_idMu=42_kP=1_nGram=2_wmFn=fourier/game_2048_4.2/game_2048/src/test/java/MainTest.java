import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main constructs a Game object with the correct initial state.
        // The board should have exactly two non-zero tiles, and the score should be 0.
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        int nonZeroTileCount = 0;

        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles initially.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a single merge occurs when moving LEFT, no double merges happen, and the score is correctly updated.
        // Disable spawn to ensure the state remains predictable.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        boolean moveResult = game.move(Main.Direction.LEFT);

        assertTrue(moveResult, "Move should return true as the board changed.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging tiles.");
        assertArrayEquals(expectedBoard, actualBoard, "Board state should match expected state after move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        // Enable spawn to check that no tile is spawned during a no-op move.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        boolean moveResult = game.move(Main.Direction.LEFT);

        assertFalse(moveResult, "Move should return false as the board did not change.");
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
        assertArrayEquals(expectedBoard, actualBoard, "Board state should remain unchanged after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection works correctly when a tile reaches 2048.
        // Disable spawn to ensure the state remains predictable.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        boolean isWon = game.isWon();

        assertTrue(isWon, "isWon should return true as there is a 2048 tile on the board.");
    }
}