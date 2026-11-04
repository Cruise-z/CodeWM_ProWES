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
     * Tests that the main application can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that Main can be instantiated and its main method can be called
        // without throwing exceptions. This is a basic sanity check.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the game rules.
     * Specifically tests that a valid move can be made and the win condition can be checked.
     */
    @Test
    public void testBasicGameRule() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that players and rules are properly initialized
        assertNotNull(game);
        
        // Test the rules directly
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test that a move at position (0,0) is valid when the cell is empty
        assertTrue(rules.isValidMove(0, 0));
        
        // Place a mark at position (0,0)
        assertTrue(rules.placeMark(0, 0, 'X'));
        
        // Verify that the move is no longer valid after placing a mark
        assertFalse(rules.isValidMove(0, 0));
        
        // Test win condition checking - should return false initially
        assertFalse(rules.checkWinCondition());
        
        // Place more marks to create a potential win condition
        rules.placeMark(0, 1, 'X');
        rules.placeMark(0, 2, 'X');
        rules.placeMark(0, 3, 'X');
        rules.placeMark(0, 4, 'X');
        
        // Check that the win condition is met for the current player
        assertTrue(rules.checkWinCondition());
    }
}