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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game lifecycle methods can be called without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently stubs, we just verify they don't throw
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * Specifically checks that a valid move is accepted when the position is
     * within bounds, unoccupied, and uses a valid player symbol.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) with symbol 'X'
        assertTrue(rules.isValidMove(0, 0, 'X'), 
                   "A valid move at position (0, 0) with symbol 'X' should be accepted");
        
        // Test another valid move at position (14, 14) with symbol 'O'
        assertTrue(rules.isValidMove(14, 14, 'O'), 
                   "A valid move at position (14, 14) with symbol 'O' should be accepted");
        
        // Test invalid move due to out of bounds (row too large)
        assertFalse(rules.isValidMove(15, 0, 'X'), 
                    "An invalid move with row out of bounds should be rejected");
        
        // Test invalid move due to out of bounds (column too large)
        assertFalse(rules.isValidMove(0, 15, 'O'), 
                    "An invalid move with column out of bounds should be rejected");
        
        // Test invalid move due to occupied position
        rules.makeMove(0, 0, 'X'); // Make a move to occupy position (0, 0)
        assertFalse(rules.isValidMove(0, 0, 'O'), 
                    "An invalid move on an occupied position should be rejected");
        
        // Test invalid move due to invalid symbol
        assertFalse(rules.isValidMove(1, 1, 'Z'), 
                    "An invalid move with invalid symbol should be rejected");
    }
}