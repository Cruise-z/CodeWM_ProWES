// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Call Main.main with no arguments
        Main.main(new String[0]);
        // Since the method is a no-op by design and does nothing, there is nothing specific to verify.
        // This test merely confirms the method runs without exceptions.
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A06 | Main.CaroGame | public Character getWinner()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A10 | Main.CaroGame | public void reset()
    // A03 | Main.CaroGame | public int getSize()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    @Test
    public void testRowWinHorizontally() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(10);

        // Play sequence for test
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertTrue(game.play(1, 0));
        Assertions.assertTrue(game.play(0, 1));
        Assertions.assertTrue(game.play(1, 1));
        Assertions.assertTrue(game.play(0, 2));
        Assertions.assertTrue(game.play(1, 2));
        Assertions.assertTrue(game.play(0, 3));
        Assertions.assertTrue(game.play(1, 3));
        Assertions.assertTrue(game.play(0, 4)); 

        // Expected results verification 
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner());
        Assertions.assertFalse(game.isDraw()); 
        Assertions.assertEquals(9, game.getHistorySize());

        // Verify cells in horizontal win row (row 0, columns 0-4)
        for (int i = 0; i <= 4; i++) {
            Assertions.assertEquals('X', game.getCell(0, i));
        }

        // Verify currentPlayer remains 'X' after terminal win state 
        Assertions.assertEquals('X', game.getCurrentPlayer());
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A03 | Main.CaroGame | public int getSize()
    // A04 | Main.CaroGame | public char getCurrentPlayer()   
    // A07 | Main.CaroGame | public boolean isDraw()   
    // A06 | Main.CaroGame | public Character getWinner()
    // A10 | Main.CaroGame | public void reset()   
    @Test
    public void testInvalidMoveInvariance() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(3);

        // Play sequence for test
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertFalse(game.play(0, 0));
            
        // Expected results verification 
        Assertions.assertEquals(1, game.getHistorySize());

        // Verify first move cell is 'X' and remains so
        Assertions.assertEquals('X', game.getCell(0, 0));
            
        // Verify currentPlayer is toggled to 'O' after the invalid move
        Assertions.assertEquals('O', game.getCurrentPlayer());
            
        // Verify no win state 
        Assertions.assertNull(game.getWinner());
            
        // Verify no draw state 
        Assertions.assertFalse(game.isDraw());  
    }
}