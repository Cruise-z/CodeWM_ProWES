import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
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
        int nonZeroTileCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Score should be 0 initially.");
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
        assertTrue(game.move(Main.Direction.LEFT), "Move should be possible.");
        
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after single merge left is incorrect.");
        assertEquals(4, game.getScore(), "Score should be incremented by 4 after single merge.");
        
        assertFalse(game.move(Main.Direction.LEFT), "Second left move should be a no-op as there's no consecutive same values.");
        
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after second left move is incorrect.");
        assertEquals(4, game.getScore(), "Score should not increase after second left move as it was no-op.");
        
        assertFalse(game.isWon(), "Player should not have won yet.");
        
        game.setBoardFixture(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);
        
        assertTrue(game.isWon(), "Player should have won as there's a tile with value 2048.");
        
        assertFalse(game.isLost(), "Player should not have lost yet.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, false);
        
        assertTrue(game.isLost(), "Player should lose as there's no possible move left.");
        
        game.reset();
        
        int[][] resettedBoard = game.getBoard();
        int resettedNonZeroTileCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (resettedBoard[r][c] != 0) {
                    resettedNonZeroTileCount++;
                }
            }
        }
        assertEquals(2, resettedNonZeroTileCount, "There should be exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Score should be 0 after game reset.");
        
        assertFalse(game.isWon(), "Player should not have won yet.");
        
        assertFalse(game.isLost(), "Player should not have lost yet.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, false);
        
        assertTrue(game.isLost(), "Player should lose as there's no possible move left.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, true);
        
        assertFalse(game.isWon(), "Player should not have won yet.");
        
        assertFalse(game.isLost(), "Player should lose as there's no possible move left.");
        
        game.setBoardFixture(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);
        
        assertTrue(game.isWon(), "Player should lose as there's no possible move left.");
        
        assertFalse(game.isLost(), "Player should lose as there's no possible move left.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, true);

        assertTrue(game.isLost(), "Player should lose as there's no possible move left.");
        
        assertFalse(game.isWon(), "Player should lose as there's no possible move left.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, false);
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

        assertFalse(game.move(Main.Direction.LEFT), "Should not have moved.");
        
        assertArrayEquals(fixtureBoard, game.getBoard(), "Should not have spawned a tile as the move is a no-op.");
        
        assertEquals(0, game.getScore(), "Should not have scored anything.");
        
        assertFalse(game.isWon(), "Should not have won yet.");
        
        assertFalse(game.isLost(), "Should not have lost yet.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, true);

        assertFalse(game.isWon(), "Should not have won yet.");
        
        assertTrue(game.isLost(), "Should have lost.");
        
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        }, false);
    }

    @Test
    public void testWinDetection() {
        int[][] winBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        
        game.setBoardFixture(winBoard, false);
        
        assertTrue(game.isWon(), "Should have won as there's a tile with value 2048.");
        
        assertFalse(game.isLost(), "Should not have lost yet.");
        
        int[][] nonWinBoard = {
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        };
        
        game.setBoardFixture(nonWinBoard, false);
        
        assertFalse(game.isWon(), "Should not have won yet.");
        
        assertTrue(game.isLost(), "Should have lost.");
        
        game.setBoardFixture(nonWinBoard, true);

        assertFalse(game.isWon(), "Should not have won yet.");
        
        assertTrue(game.isLost(), "Should have lost.");
        
        game.setBoardFixture(nonWinBoard, false);
    }
}