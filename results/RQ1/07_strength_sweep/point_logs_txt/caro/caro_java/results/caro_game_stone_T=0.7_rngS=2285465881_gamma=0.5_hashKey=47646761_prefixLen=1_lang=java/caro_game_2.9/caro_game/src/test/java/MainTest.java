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
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently stubs, we just verify
            // they don't throw exceptions
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * Ensures that moves within the board boundaries and on empty positions
     * are correctly identified as valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) - should be valid since it's empty
        assertTrue(rules.isValidMove(0, 0), "Position (0, 0) should be valid");
        
        // Test placing a symbol at (0, 0)
        assertTrue(rules.placeSymbol(0, 0, 'X'), "Should be able to place symbol at (0, 0)");
        
        // Test that the same position is now invalid after placing a symbol
        assertFalse(rules.isValidMove(0, 0), "Position (0, 0) should be invalid after placing a symbol");
        
        // Test invalid moves outside boundaries
        assertFalse(rules.isValidMove(-1, 0), "Row -1 should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Column -1 should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Row 15 should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Column 15 should be invalid");
    }
}