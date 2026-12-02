import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Arrange & Act
        Main.main(new String[0]);

        // Assert: Since the function is expected to return normally without exceptions and no observable side effects, 
        // there is no specific assertion for the return value. The absence of an exception is the pass condition here.
    }

    @Test
    void testRowWinHorizontally() {
        // Arrange
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Act
        assertTrue(caroGame.play(0, 0)); // 'X'
        assertTrue(caroGame.play(1, 0)); // 'O'
        assertTrue(caroGame.play(0, 1)); // 'X'
        assertTrue(caroGame.play(1, 1)); // 'O'
        assertTrue(caroGame.play(0, 2)); // 'X'
        assertTrue(caroGame.play(1, 2)); // 'O'
        assertTrue(caroGame.play(0, 3)); // 'X'
        assertTrue(caroGame.play(1, 3)); // 'O'
        assertTrue(caroGame.play(0, 4)); // 'X'

        // Assert
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));
    }

    @Test
    void testInvalidMoveInvariance() {
        // Arrange
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Act
        assertTrue(caroGame.play(0, 0)); // 'X'
        assertFalse(caroGame.play(0, 0)); // 'O' tries to place on already occupied cell (0, 0)

        // Assert
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertFalse(caroGame.isDraw());
        assertFalse(caroGame.isDraw());
        assertEquals(Character.valueOf(null), caroGame.getWinner());
    }
}