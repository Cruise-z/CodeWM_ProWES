import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.CaroGame caroGame;

    @BeforeEach
    void setUp() {
        caroGame = new Main.CaroGame(3);
    }

    @Test
    void testInvalidMoveInvariance() {
        assertTrue(caroGame.play(0, 0)); // First move is valid
        assertFalse(caroGame.play(0, 0)); // Second move is invalid, same spot
        assertEquals(Character.valueOf('O'), Character.valueOf(caroGame.getCurrentPlayer())); // Current player remains 'O'
        assertEquals(1, caroGame.getHistorySize()); // History remains 1
        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 0))); // Cell (0,0) remains 'X'
        assertFalse(Boolean.TRUE.equals(caroGame.isDraw())); // No draw condition
    }

    @Test
    void testMainEntrypoint() {
        try {
            Main.main(new String[0]); // main() should run without exception
        } catch (Exception e) {
            throw new AssertionError("Main.main should run without throwing an exception");
        }
    }

    @Test
    void testRowWinHorizontally() {
        caroGame = new Main.CaroGame(10);
        
        assertTrue(caroGame.play(0, 0)); 
        assertTrue(caroGame.play(1, 0)); 
        assertTrue(caroGame.play(0, 1)); 
        assertTrue(caroGame.play(1, 1)); 
        assertTrue(caroGame.play(0, 2)); 
        assertTrue(caroGame.play(1, 2)); 
        assertTrue(caroGame.play(0, 3)); 
        assertTrue(caroGame.play(1, 3)); 
        assertTrue(caroGame.play(0, 4)); 

        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getWinner()));
        assertFalse(Boolean.TRUE.equals(caroGame.isDraw()));
        assertEquals(9, caroGame.getHistorySize());
        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 0)));
        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 1)));
        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 2)));
        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 3)));
        assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 4)));
    }
}