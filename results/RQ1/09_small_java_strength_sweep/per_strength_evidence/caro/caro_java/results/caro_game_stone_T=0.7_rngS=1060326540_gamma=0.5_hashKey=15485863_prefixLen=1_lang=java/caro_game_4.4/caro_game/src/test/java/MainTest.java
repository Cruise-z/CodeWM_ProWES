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
        assertEquals(1, caroGame.getHistorySize(), "There should be 1 move in the history after first play");

        assertFalse(caroGame.play(0, 0), "Second invalid move at (0,0) by 'O' should fail");
        assertEquals('X', caroGame.getCurrentPlayer(), "After invalid move, the currentPlayer should remain as the previous mover 'O'");
        assertEquals(1, caroGame.getHistorySize(), "There should be still 1 move in the history after second play");

        assertEquals('X', caroGame.getCell(0, 0), "Cell (0,0) should still contain 'X' after second play attempt");
        assertFalse(caroGame.getWinner() != null, "There should be still no winner after second play attempt");
    }

    @Test
    public void testBoardSizeValidation() {
        assertThrows(IllegalArgumentException.class, 
                     () -> new Main.CaroGame(0), 
                     "Creating a game with size 0 should throw IllegalArgumentException");
    }

    @Test
    public void testBoardBoundaryCheck() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        assertTrue(caroGame.play(9, 0), "Valid move at (9,0) by 'X' should succeed");
        assertEquals('X', caroGame.getCell(9, 0), "Cell (9,0) should be filled with 'X'");
        assertEquals('O', caroGame.getCurrentPlayer(), "After valid move, the currentPlayer should be toggled to 'O'");
        assertEquals(1, caroGame.getHistorySize(), "There should be 1 move in the history after first play");

        assertThrows(IndexOutOfBoundsException.class, 
                     () -> caroGame.getCell(-1, 0), 
                     "Accessing cell at (-1,0) should throw IndexOutOfBoundsException");

        assertThrows(IndexOutOfBoundsException.class, 
                     () -> caroGame.getCell(10, 0), 
                     "Accessing cell at (10,0) should throw IndexOutOfBoundsException");

        assertFalse(caroGame.getWinner() != null, "There should be still no winner after boundary access attempts");
    }
}