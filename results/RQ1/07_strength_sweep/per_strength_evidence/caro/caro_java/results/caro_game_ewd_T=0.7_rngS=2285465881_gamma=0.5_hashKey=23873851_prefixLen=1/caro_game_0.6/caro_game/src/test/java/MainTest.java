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
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started without exceptions.
     * This validates basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures the Main class can be instantiated and run
        // without throwing exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Rules class.
     * Specifically tests that a valid move can be made and the board state is updated correctly.
     */
    @Test
    public void testBasicRuleFunctionality() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Verify initial state
        assertEquals(' ', rules.getCell(0, 0), "Initial board cell should be empty");
        assertEquals('X', rules.getCurrentPlayer(), "First player should be X");
        
        // Make a valid move
        assertTrue(rules.makeMove(0, 0), "Valid move should succeed");
        
        // Verify the move was made
        assertEquals('X', rules.getCell(0, 0), "Cell should contain the first player's mark");
        assertEquals('O', rules.getCurrentPlayer(), "Second player should be next");
        
        // Try to make another move at the same position (should fail)
        assertFalse(rules.makeMove(0, 0), "Move on occupied cell should fail");
        
        // Verify the board state remains unchanged
        assertEquals('X', rules.getCell(0, 0), "Occupied cell should remain unchanged");
        assertEquals('O', rules.getCurrentPlayer(), "Current player should remain the same");
    }
}