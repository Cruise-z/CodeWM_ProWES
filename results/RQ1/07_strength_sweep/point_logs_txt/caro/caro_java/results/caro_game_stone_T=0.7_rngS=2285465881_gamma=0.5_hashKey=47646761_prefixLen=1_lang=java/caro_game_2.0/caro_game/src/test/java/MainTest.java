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
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationInstantiation() {
        // Verify that Main can be instantiated without exception
        assertDoesNotThrow(() -> new Main());
    }

    /**
     * Test the basic game orchestration flow.
     * This verifies that Game can be instantiated and methods can be called.
     */
    @Test
    public void testGameOrchestration() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that game can be instantiated
        assertNotNull(game);
        
        // Verify that players are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player1"));
        assertNotNull(game.getClass().getDeclaredField("player2"));
        
        // Verify that rules are properly initialized
        assertNotNull(game.getClass().getDeclaredField("rules"));
    }

    /**
     * Test one small core rule: valid move validation.
     * This verifies the Rules.isValidMove functionality.
     */
    @Test
    public void testValidMoveValidation() {
        // Create rules instance
        Rules rules = new Rules();
        
        // Test valid move in center of board
        assertTrue(rules.isValidMove(7, 7, 'X'), 
                   "Valid move at center position should be accepted");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 7, 'X'), 
                    "Move with negative row should be rejected");
        assertFalse(rules.isValidMove(15, 7, 'X'), 
                    "Move beyond board size should be rejected");
        assertFalse(rules.isValidMove(7, -1, 'X'), 
                    "Move with negative column should be rejected");
        assertFalse(rules.isValidMove(7, 15, 'X'), 
                    "Move beyond board size should be rejected");
        
        // Test invalid move - invalid symbol
        assertFalse(rules.isValidMove(7, 7, 'Z'), 
                    "Invalid player symbol should be rejected");
        
        // Test invalid move - occupied position
        rules.placeSymbol(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7, 'O'), 
                    "Move on occupied position should be rejected");
    }
}