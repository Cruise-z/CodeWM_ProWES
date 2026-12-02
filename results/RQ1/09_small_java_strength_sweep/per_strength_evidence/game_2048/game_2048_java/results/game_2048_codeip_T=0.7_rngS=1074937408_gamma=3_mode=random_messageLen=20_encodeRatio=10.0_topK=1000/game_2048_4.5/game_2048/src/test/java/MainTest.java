
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new game for each test
        game = new Main.Game();
        // Ensure that post-move spawn is disabled to test deterministic states
        game.setBoardFixture(game.getBoard(), false);
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Check if the game has exactly two non-zero tiles and score is 0
        Main.Game newGame = new Main.Game();
        assertEquals(0, newGame.getScore());
        assertEquals(2, countNonZeroTiles(newGame.getBoard()));
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Fixture row with two merges: [4,4,4,4]
        // Expected after LEFT move: [8,4,4,0], score increase: 8
        // Expected after LEFT move: [8,4,4,0], score increase: another 8, final board [8,8,0,0], score: 8 + 8 = 16
        // Expected after LEFT move: [8,8,0,0], score increase: another 8, final board [16,0,0,0], score: 8 + 8 + 8 = 24
        // Expected after LEFT move: [16,0,0,0], score increase: another 8, final board [32,0,0,0], score: 8 + 8 + 8 = 24 (no change)
        // Use fixture with spawn disabled to test single merge rule and score accumulation only

        // Initialize a specific board fixture
        int[][] boardFixture = {
            {4, 4, 4, 4},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // First move LEFT
        assertTrue(game.move(Main.Direction.LEFT));
        assertArrayEquals(new int[][]{
                {8, 4, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, game.getBoard());
        assertEquals(8, game.getScore()); 

        // Second move LEFT
        assertTrue(game.move(Main.Direction.LEFT));
        assertArrayEquals(new int[][]{
                {8, 8, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, game.getBoard());
        assertEquals(16, game.getScore()); 

        // Third move LEFT
        assertTrue(game.move(Main.Direction.LEFT));
        assertArrayEquals(new int[][]{
                {16, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, game.getBoard());
        assertEquals(24, game.getScore()); 

        // Fourth move LEFT (no change)
        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(new int[][]{
                {16, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, game.getBoard());
        assertEquals(24, game.getScore()); 
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Fixture row with no merge possible: [2,0,0,0]
        // Expected after LEFT move: board and score unchanged, spawn does not occur (disabled)
        // Use fixture with spawn disabled to test no op scenario without interference from spawn behavior

        // Initialize a specific board fixture
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move LEFT
        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, game.getBoard());
        assertEquals(0, game.getScore()); 
    }

    @Test
    public void testWinDetection() {
        // Fixture board containing a 2048 tile, spawn disabled to test deterministic win state
        // Expected: isWon() should return true

        // Initialize a specific board fixture with a 2048 tile present
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check if the game is won
        assertTrue(game.isWon());
    }

    private static int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int i = 0; i < Main.Game.GRID_SIZE; i++) {
            for (int j = 0; j < Main.Game.GRID_SIZE; j++) {
                if (board[i][j] > 0) count++;
            }
        }
        return count;
    }
}