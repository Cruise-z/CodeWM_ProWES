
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
        int emptyCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) {
                    emptyCount++;
                }
            }
        }
        assertEquals(14, emptyCount, "There should be exactly 14 zeros after initializing the board.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where a single move left results in a merge and score accumulation
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test outcome
            
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should be considered successful.");
        
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should match expected after merging.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where a single move left results in no action taken
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn to check for no spawn on no-op
            
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be considered successful.");
        
        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()), "Board should remain unchanged on no-op");
        assertEquals(0, game.getScore(), "Score should remain at 0 on no-op");
    }

    @Test
    public void testWinDetection() {
        // Setup a board where a single move results in a win condition
        int[][] fixtureBoard = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 2048, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test outcome
            
        assertFalse(game.isWon(), "Win should not be detected if spawn is enabled and score does not meet criteria");

        // Setup a board where a single move results in a win condition
        fixtureBoard = new int[][] {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 2048, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test outcome
            
        assertTrue(game.isWon(), "Win should be detected if 2048 tile exists on board.");
    }
}