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
        int[][] board = game.getBoard();
        int score = game.getScore();

        int nonZeroTilesCount = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move left must change board.");
        int[][] boardAfterMove = game.getBoard();
        assertEquals(4, boardAfterMove[0][0], "First cell must have value 4.");
        assertEquals(2, boardAfterMove[0][1], "Second cell must have value 2.");
        assertEquals(0, boardAfterMove[0][2], "Third cell must have value 0.");
        assertEquals(0, boardAfterMove[0][3], "Fourth cell must have value 0.");
        assertEquals(4, game.getScore(), "Score after move must increase by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move left must not change board.");
        int[][] boardAfterMove = game.getBoard();
        assertEquals(2, boardAfterMove[0][0], "First cell must have value 2.");
        assertEquals(0, boardAfterMove[0][1], "Second cell must have value 0.");
        assertEquals(0, boardAfterMove[0][2], "Third cell must have value 0.");
        assertEquals(0, boardAfterMove[0][3], "Fourth cell must have value 0.");
        assertEquals(0, game.getScore(), "Score after move must remain 0.");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.isWon(), "Win detection must return true if a 2048 tile is present.");
    }
}