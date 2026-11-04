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
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Create an instance of Main to verify it can be instantiated
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game field should be initialized");
    }

    /**
     * Test the basic game flow by starting and ending the game.
     * This verifies the core game orchestration functionality.
     */
    @Test
    public void testGameStartAndEnd() {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.startGame();
        
        // End the game
        game.endGame();
        
        // Verify that the game can be started and ended without issues
        assertTrue(true, "Game start and end should not throw exceptions");
    }

    /**
     * Test that the rules validation works correctly for valid moves.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testValidMoveValidation() {
        // Create rules with a default board size
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        boolean isValid = rules.isValidMove(0, 0);
        
        // Verify that the move is valid
        assertTrue(isValid, "Move at (0, 0) should be valid");
        
        // Test another valid move at position (7, 7)
        isValid = rules.isValidMove(7, 7);
        
        // Verify that the move is valid
        assertTrue(isValid, "Move at (7, 7) should be valid");
    }

    /**
     * Test that the rules validation correctly identifies invalid moves.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testInvalidMoveValidation() {
        // Create rules with a default board size
        Rules rules = new Rules();
        
        // Test an invalid move outside the board boundaries
        boolean isValid = rules.isValidMove(-1, 0);
        
        // Verify that the move is invalid
        assertFalse(isValid, "Move at (-1, 0) should be invalid");
        
        // Test another invalid move outside the board boundaries
        isValid = rules.isValidMove(0, 15);
        
        // Verify that the move is invalid
        assertFalse(isValid, "Move at (0, 15) should be invalid");
    }

    /**
     * Test player creation and basic properties.
     * This verifies player entity functionality.
     */
    @Test
    public void testPlayerCreation() {
        // Create a player with custom ID and symbol
        Player player = new Player(2, 'O');
        
        // Verify player ID
        assertEquals(2, player.getPlayerId(), "Player ID should match");
        
        // Verify player symbol
        assertEquals('O', player.getSymbol(), "Player symbol should match");
        
        // Create a default player
        Player defaultPlayer = new Player();
        
        // Verify default player ID
        assertEquals(1, defaultPlayer.getPlayerId(), "Default player ID should be 1");
        
        // Verify default player symbol
        assertEquals('X', defaultPlayer.getSymbol(), "Default player symbol should be 'X'");
    }

    /**
     * Test that players can make moves.
     * This verifies player action functionality.
     */
    @Test
    public void testPlayerMove() {
        // Create a player
        Player player = new Player(1, 'X');
        
        // Make a move
        boolean moveSuccess = player.makeMove(0, 0);
        
        // Verify that the move was successful
        assertTrue(moveSuccess, "Player move should succeed");
    }
}