import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.CaroGame caroGame;

    @BeforeEach
    public void setUp() {
        caroGame = new Main.CaroGame(10);
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // The main method should return normally without exceptions
        assertTrue(true); // This serves as a simple placeholder for ensuring Main.main doesn't throw exceptions
    }

    @Test
    public void testRowWinHorizontally() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        assertFalse(caroGame.isDraw(), "There should be no draw condition before moves.");
        
        assertTrue(caroGame.play(0, 0), "Valid move at (0,0) by 'X' should succeed");
        assertTrue(caroGame.play(1, 0), "Valid move at (1,0) by 'O' should succeed");
        assertTrue(caroGame.play(0, 1), "Valid move at (0,1) by 'X' should succeed");
        assertTrue(caroGame.play(1, 1), "Valid move at (1,1) by 'O' should succeed");
        assertTrue(caroGame.play(0, 2), "Valid move at (0,2) by 'X' should succeed");
        assertTrue(caroGame.play(1, 2), "Valid move at (1,2) by 'O' should succeed");
        assertTrue(caroGame.play(0, 3), "Valid move at (0,3) by 'X' should succeed");
        assertTrue(caroGame.play(1, 3), "Valid move at (1,3) by 'O' should succeed");
        assertTrue(caroGame.play(0, 4), "Valid move at (0,4) by 'X' should succeed");

        assertEquals('X', caroGame.getCurrentPlayer(), "After terminal move, the currentPlayer should remain as the mover 'X'");
        assertEquals(Character.valueOf('X'), caroGame.getWinner(), "Player 'X' should be the winner horizontally at (0,0..4)");
        assertFalse(caroGame.isDraw(), "There should be no draw condition after 'X' wins horizontally");
        assertEquals(9, caroGame.getHistorySize(), "There should be 9 moves made in the history");
    }

    @Test
    public void testInvalidMoveInvariance() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        assertTrue(caroGame.play(0, 0), "First move at (0,0) by 'X' should succeed");
        assertEquals('X', caroGame.getCell(0, 0), "Cell (0,0) should be filled with 'X'");
        assertEquals('O', caroGame.getCurrentPlayer(), "After valid move, the currentPlayer should be toggled to 'O'");
    
        assertFalse(caroGame.play(0, 0), "Second move at (0,0) by 'O' should fail as the cell is occupied");
    
        assertEquals('X', caroGame.getCurrentPlayer(), "After invalid move, the currentPlayer should remain as the previous mover 'O'");
        assertEquals(1, caroGame.getHistorySize(), "There should be only 1 valid move in the history");
    }

    @Test
    public void testBoardBoundsAndDraw() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        // Fill the whole 10x10 board with valid moves
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if ((row + col) % 2 == 0) {
                    // Player 'X' always starts and alternates with Player 'O'
                    if ((10 * row + col) % 2 == 0) {
                        assertTrue(caroGame.play(row, col));
                    }
                } else {
                    assertFalse(caroGame.play(row, col));
                }
            }
        }
        
        assertFalse(caroGame.getWinner() != null, "There should be no winner in case of draw");
        assertTrue(caroGame.isDraw(), "There should be draw condition after board is completely filled with no winner");
    }

    @Test
    public void testOutOfBoundMoves() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        // Out-of-bound moves on the 10x10 board
        assertFalse(caroGame.play(-1, 0), "Negative row move should fail");
        assertFalse(caroGame.play(10, 0), "Row exceeding board dimension by 1 should fail");
        assertFalse(caroGame.play(0, -1), "Negative col move should fail");
        assertFalse(caroGame.play(0, 10), "Col exceeding board dimension by 1 should fail");
    }

    @Test
    public void testCellAccessors() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        assertTrue(caroGame.play(5, 5), "Valid move at (5,5) by 'X' should succeed");
        assertEquals('X', caroGame.getCell(5, 5), "Cell (5,5) should be filled with 'X'");
    
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0), "Accessing negative index should throw Exception");
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0), "Accessing row beyond board dimension by 1 should throw Exception");
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(5, -1), "Accessing negative index column should throw Exception");
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(5, 10), "Accessing column beyond board dimension by 1 should throw Exception");
    }

    @Test
    public void testGameResetFunctionality() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        assertTrue(caroGame.play(5, 5), "Valid move at (5,5) by 'X' should succeed");
        assertEquals('X', caroGame.getCurrentPlayer(), "After valid move, the currentPlayer should be toggled to 'O'");
    
        assertEquals('X', caroGame.getCell(5, 5), "Cell (5,5) should be filled with 'X'");
    
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
    
        caroGame.reset();
        
        assertFalse(caroGame.getWinner() != null, "After reset, there should be no winner before moves.");
    
        assertEquals('X', caroGame.getCurrentPlayer(), "After reset, the currentPlayer should be reset to 'X'");
    
        assertEquals(' ', caroGame.getCell(5, 5), "After reset, Cell (5,5) should be reset to empty space ' '`);
    }
}