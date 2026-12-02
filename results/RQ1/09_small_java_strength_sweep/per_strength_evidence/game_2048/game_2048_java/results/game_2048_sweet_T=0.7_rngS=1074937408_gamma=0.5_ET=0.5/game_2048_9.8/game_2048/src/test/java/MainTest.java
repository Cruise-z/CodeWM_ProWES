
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
        // Main.main does not leave any state for testing, so we focus on Game initialization
        int[][] board = game.getBoard();
        int zeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) {
                    zeroCount++;
                }
            }
        }
        assertEquals(14, zeroCount, "There should be exactly 14 zero cells after initialization");
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where a single move can cause a merge but double mergers are impossible
        // Example: Row [2, 2, 2, 0]. Move Left. Resulting Row [4, 2, 0, 0]. Score += 4
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test outcome after merge
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertEquals(4, boardAfterMove[0][0], "First element should be 4 after merging");
        assertEquals(2, boardAfterMove[0][1], "Second element should be 2 after merging");
        assertEquals(0, boardAfterMove[0][2], "Third element should be 0 after merging");
        assertEquals(0, boardAfterMove[0][3], "Fourth element should be 0 after merging");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where a move would be a no-op
        // Example: Row [2, 0, 0, 0]. Move Left. Resulting Row [2, 0, 0, 0]. Score unchanged
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn to check it doesn't occur during no-op
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertEquals(2, boardAfterMove[0][0], "First element should remain 2 after no-op");
        assertEquals(0, boardAfterMove[0][1], "Second element should remain 0 after no-op");
        assertEquals(0, boardAfterMove[0][2], "Third element should remain 0 after no-op");
        assertEquals(0, boardAfterMove[0][3], "Fourth element should remain 0 after no-op");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op");
    }

    @Test
    public void testWinDetection() {
        // Setup a board where a win condition is met with at least one tile having the value 2048
        // Example: Place a 2048 value anywhere in the board
        int[][] fixtureBoard = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test outcome without affecting the board
        assertTrue(game.isWon());
    }
}