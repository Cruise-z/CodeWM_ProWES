// src/test/java/MainTest.java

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
        
        assertTrue(caroGame.play(0, 0));  // X
        assertTrue(caroGame.play(1, 0));  // O
        assertTrue(caroGame.play(0, 1));  // X
        assertTrue(caroGame.play(1, 1));  // O
        assertTrue(caroGame.play(0, 2));  // X
        assertTrue(caroGame.play(1, 2));  // O
        assertTrue(caroGame.play(0, 3));  // X
        assertTrue(caroGame.play(1, 3));  // O
        assertTrue(caroGame.play(0, 4));  // X

        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));
        
        assertEquals('O', caroGame.getCurrentPlayer(), "After a terminal move, the currentPlayer should remain the mover.");
        
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0), "Should throw on index out of bounds");
    }

    @Test
    public void testInvalidMoveInvariance() {
        assertFalse(caroGame.getWinner() != null, "There should be no winner before moves.");
        
        assertTrue(caroGame.play(0, 0));  // X
        assertFalse(caroGame.play(0, 0)); // Attempting to play again on the same spot
        
        assertEquals('X', caroGame.getCurrentPlayer(), "After an illegal move, the currentPlayer should be toggled.");
        
        assertEquals(1, caroGame.getHistorySize());
        
        assertEquals('X', caroGame.getCell(0, 0));
        
        assertFalse(caroGame.getWinner() != null, "There should be no winner after an illegal move.");

        assertFalse(caroGame.isDraw(), "There should be no draw yet.");
        
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0), "Should throw on index out of bounds");
    }
}