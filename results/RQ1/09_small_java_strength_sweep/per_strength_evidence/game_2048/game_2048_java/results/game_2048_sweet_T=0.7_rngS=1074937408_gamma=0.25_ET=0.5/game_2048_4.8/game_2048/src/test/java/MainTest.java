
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
        // Main.main does not change game state directly; just creating a Game
        Main.main(new String[]{});
        assertFalse(isGameStateEmpty(game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where one move (LEFT) should result in a single merge and updated score
        int[][] boardState = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // spawn enabled=false to ensure no additional spawning during the test
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] expectedState = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedState, game.getBoard());
        assertEquals(4, game.getScore()); // 2+2=4; Score += 4
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where one move (LEFT) should result in no change because no tiles can be merged
        int[][] boardState = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // spawn enabled=true, which is irrelevant as the board won't change
        assertFalse(game.move(Main.Direction.LEFT));
        // No changes in the board
        assertArrayEquals(boardState, game.getBoard());
        // No changes in the score
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup a board where one tile has the value >= 2048, which is considered a win
        int[][] boardState = {
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // spawn enabled=false as the test checks for pre-existing condition
        // Verify game win scenario
        assertTrue(game.isWon());
        assertFalse(game.isLost());
    }

    private boolean isGameStateEmpty(int[][] board) {
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }
}