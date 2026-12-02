import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        int[][] initialBoard = game.getBoard();
        int nonZeroTileCount = 0;
        int score = game.getScore();

        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (initialBoard[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assert score == 0 : "Initial score should be 0";
        assert nonZeroTileCount == 2 : "There should be exactly two non-zero tiles in the initial state";
        assert !game.isWon() : "Game should not be won at the initial state";
        assert !game.isLost() : "Game should not be lost at the initial state";
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] initialBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int expectedScore = 4;

        assertArraysEqual(game.getBoard(), expectedBoard) : "After moving LEFT, the board should match the expected board layout";
        assert game.getScore() == expectedScore : "After moving LEFT, the score should be incremented by 4";
        assert !game.isWon() : "Game should not be won after a single move";
        assert !game.isLost() : "Game should not be lost after a single move";
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] initialBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int expectedScore = 0;

        assertArraysEqual(game.getBoard(), expectedBoard) : "After a no-op LEFT move, the board should be the same";
        assert game.getScore() == expectedScore : "After a no-op LEFT move, the score should be 0";
        assert !game.isWon() : "Game should not be won after a no-op move";
        assert !game.isLost() : "Game should not be lost after a no-op move";
    }

    @Test
    public void testWinDetection() {
        int[][] initialBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        assert game.isWon() : "Game should be detected as won when a tile reaches value 2048";
        assert !game.isLost() : "Game should not be detected as lost if it's won";
    }

    // Utility function to compare boards
    private void assertArraysEqual(int[][] actual, int[][] expected) {
        assert actual.length == expected.length && actual[0].length == expected[0].length :
                "Arrays dimensions do not match.";

        for (int r = 0; r < actual.length; r++) {
            for (int c = 0; c < actual[r].length; c++) {
                if (actual[r][c] != expected[r][c]) {
                    throw new AssertionError("Mismatched board values at position (" + r + ", " + c +
                                             "). Expected " + expected[r][c] + ", got " + actual[r][c]);
                }
            }
        }
    }

    // Utility function to simplify the assert statement with a message
    private void assert(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}