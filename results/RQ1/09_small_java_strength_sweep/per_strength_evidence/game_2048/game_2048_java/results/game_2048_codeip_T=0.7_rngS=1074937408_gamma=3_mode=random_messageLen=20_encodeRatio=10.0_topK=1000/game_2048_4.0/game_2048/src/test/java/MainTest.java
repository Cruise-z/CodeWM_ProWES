
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game for each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        // Check initial game state after construction
        assertEquals(0, game.getScore());
        int[][] board = game.getBoard();
        assertEquals(16, Arrays.stream(board)
                              .flatMapToInt(Arrays::stream)
                              .filter(x -> x != 0)
                              .count()); // Should have exactly two non-zero tiles
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        // Set a specific board fixture and perform a move to test single merge
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false); // Spawn disabled to avoid interference

        assertTrue(game.move(Main.Direction.LEFT));
        assertEquals(0, game.getBoard()[0][1]); // Check if the second tile merged
        assertEquals(0, game.getBoard()[0][2]); // Check if the third tile merged
        assertEquals(0, game.getBoard()[0][3]); // Check if the last tile remains empty
        assertEquals(4, game.getBoard()[0][0]); // Check if the first tile merged with the second tile

        assertEquals(4, game.getScore()); // Check if the score is updated correctly
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Set a specific board fixture and perform a no-op move
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true); // Spawn enabled to check no spawn on no-op

        assertFalse(game.move(Main.Direction.LEFT));
        assertEquals(boardFixture, game.getBoard()); // Check if the board remained unchanged
        assertEquals(0, game.getScore()); // Check if the score is unchanged
    }

    @Test
    void testWinDetection() {
        // A02, A10, A06
        // Set a specific board fixture with a winning tile and test win detection
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false); // Spawn disabled to avoid interference

        assertTrue(game.isWon());
    }

    // Helper function to compare two boards deeply (element-wise comparison)
    private void assertEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i]);
        }
    }
}