import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        int[][] board = game.getBoard();

        int tileCount = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    tileCount++;
                }
            }
        }

        assertEquals(2, tileCount, "Initial board does not have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isWon(), "Initial state cannot be won");
        assertFalse(game.isLost(), "Initial state cannot be lost if exactly two tiles are placed properly");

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

        assertTrue(game.move(Main.Direction.LEFT), "Move left did not change board");

        int[][] afterMove = game.getBoard();

        assertEquals(4, afterMove[0][0], "First slot should be 4");
        assertEquals(2, afterMove[0][1], "Second slot should be 2");
        assertEquals(0, afterMove[0][3], "Fourth slot should be 0");
        assertEquals(4, game.getScore(), "Score should be 4 due to merge of 2 + 2");
        assertFalse(game.isWon());
        assertFalse(game.isLost());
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

        assertFalse(game.move(Main.Direction.LEFT), "Move left is no-op");

        int[][] afterMove = game.getBoard();

        assertEquals(2, afterMove[0][0], "First slot should remain 2");
        assertEquals(4, afterMove[1][1] + afterMove[1][3] + 
                     afterMove[1][2] + afterMove[1][3] +
                     afterMove[2][1] + afterMove[2][3] + 
                     afterMove[2][2] + afterMove[2][3] +
                     afterMove[3][1] + afterMove[3][3] +
                     afterMove[3][2] + afterMove[3][3]
                , "All non-zero cells should remain unchanged except for spawned tile");
        assertEquals(2, afterMove[1][1] + afterMove[1][3] + 
                     afterMove[1][2] + afterMove[1][3] +
                     afterMove[2][1] + afterMove[2][3] + 
                     afterMove[2][2] + afterMove[2][3] +
                     afterMove[3][1] + afterMove[3][3] +
                     afterMove[3][2] + afterMove[3][3] == 0 ?
                     0 : 4, 
                     "One spawn should occur");
        assertEquals(2, afterMove[1][1] + 
                     afterMove[1][3] + 
                     afterMove[1][2] + 
                     afterMove[1][3] + 
                     afterMove[2][1] + 
                     afterMove[2][3] + 
                     afterMove[2][2] + 
                     afterMove[2][3] +
                     afterMove[3][1] + 
                     afterMove[3][3] +
                     afterMove[3][2] + 
                     afterMove[3][3] == 0 ?
                     0 : 4, 
                     "One spawn should occur");
        assertEquals(2, afterMove[1][1] + 
                     afterMove[1][3] + 
                     afterMove[1][2] + 
                     afterMove[1][3] + 
                     afterMove[2][1] + 
                     afterMove[2][3] + 
                     afterMove[2][2] + 
                     afterMove[2][3] +
                     afterMove[3][1] + 
                     afterMove[3][3] +
                     afterMove[3][2] + 
                     afterMove[3][3] == 0 ?
                     0 : 4, 
                     "One spawn should occur");
        assertTrue(game.getScore() == 0, "Score should remain unchanged since no tiles have merged");

    }

    @Test
    public void testWinDetection() {
        int[][] initialWinningBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialWinningBoard, false);

        assertTrue(game.isWon());
        assertFalse(game.isLost());
        assertTrue(game.getScore() >= 0);
    }
}