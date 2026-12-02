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
        int[][] initialBoard = game.getBoard();
        int initialScore = game.getScore();

        int nonZeroTileCount = 0;
        for (int[] row : initialBoard) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, initialScore, "Score should be 0 initially");
        assertFalse(game.isWon(), "Game should not be won initially");
        assertFalse(game.isLost(), "Game should not be lost initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match the expected state after move LEFT");
        assertEquals(expectedScore, game.getScore(), "Score should increase by 4 after merge");
        assertFalse(game.isWon(), "Game should not be won");
        assertFalse(game.isLost(), "Game should not be lost");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged after no-op move LEFT");
        assertEquals(expectedScore, game.getScore(), "Score should remain 0 after no-op move");
        assertFalse(game.isWon(), "Game should not be won");
        assertFalse(game.isLost(), "Game should not be lost");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "Game should be won when board contains a 2048 tile");
        assertFalse(game.isLost(), "Game should not be lost with a 2048 tile");
        assertEquals(0, game.getScore(), "Score should be 0 for win detection test");
    }
}