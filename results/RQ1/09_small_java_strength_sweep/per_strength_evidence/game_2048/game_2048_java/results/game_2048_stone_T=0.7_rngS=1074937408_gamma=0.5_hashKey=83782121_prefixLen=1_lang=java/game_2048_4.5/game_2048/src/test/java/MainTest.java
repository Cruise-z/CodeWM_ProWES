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
        // Main.entrypoint is a thin, headless entry that constructs a Game
        Main.main(new String[]{});

        Main.Game testGame = new Main.Game();
        int[][] board = testGame.getBoard();
        int nonZeroTileCount = 0;

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, testGame.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawn

        assertTrue(game.move(Main.Direction.LEFT), "Expected a change after LEFT move");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(4, game.getScore(), "Expected a score increase by 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, true); // Enable spawn

        assertFalse(game.move(Main.Direction.LEFT), "Expected no change after LEFT move");

        assertArrayEquals(boardFixture, game.getBoard());
        assertEquals(0, game.getScore(), "Expected no change in score");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawn

        assertTrue(game.isWon());
        assertFalse(game.isLost()); // Should be won, not lost
    }
}