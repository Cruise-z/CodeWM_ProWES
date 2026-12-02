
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
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where one move (LEFT) should result in no move and hence no spawning
        int[][] boardState = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // spawn enabled=true, which is irrelevant as the board won't change
        assertFalse(game.move(Main.Direction.LEFT));
        // No changes in board
        assertArrayEquals(boardState, game.getBoard());
        // No changes in score
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup a board where one move (no matter the direction) should result in a win due to 2048 presence
        int[][] boardState = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardState, false); // spawn enabled=false as the board won't change or spawn any tile
        assertFalse(game.isWon());
        assertFalse(game.move(Main.Direction.UP)); // simulate a move
        assertTrue(game.isWon());
    }

    private boolean isGameStateEmpty(int[][] board) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }
}