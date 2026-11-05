/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameStartup() {
        // Verify that we can create a Main instance and start the game
        Main main = new Main();
        assertNotNull(main);
        
        // Since main() is static, we'll test the game creation indirectly
        // by ensuring Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests a basic core rule: valid move placement on the board.
     * This verifies that the rules engine correctly accepts valid moves.
     */
    @Test
    public void testValidMovePlacement() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test placing a valid move at position (0,0)
        assertTrue(rules.placeMove(0, 0), "Should be able to place a move at (0,0)");
        
        // Verify the move was placed correctly
        assertEquals('X', rules.getCell(0, 0), "Cell (0,0) should contain 'X'");
        
        // Test that the next player is 'O'
        assertEquals('O', rules.getCurrentPlayer(), "Current player should be 'O' after X's move");
        
        // Place another move for player O
        assertTrue(rules.placeMove(1, 1), "Should be able to place a move at (1,1)");
        
        // Verify the second move was placed correctly
        assertEquals('O', rules.getCell(1, 1), "Cell (1,1) should contain 'O'");
        
        // Test that the player switches back to 'X'
        assertEquals('X', rules.getCurrentPlayer(), "Current player should be 'X' after O's move");
    }

    /**
     * Tests that invalid moves are correctly rejected.
     * This verifies that the rules engine correctly rejects invalid moves.
     */
    @Test
    public void testInvalidMoveRejection() {
        Rules rules = new Rules();
        
        // Try to place a move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Place a valid move first
        assertTrue(rules.placeMove(0, 0), "First move should be valid");
        
        // Try to place a move on an occupied cell
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}